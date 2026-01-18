package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.cosmosapicontract.dto.*;
import edu.rutmiit.demo.cosmosapicontract.exception.MissionCodeAlreadyExistsException;
import edu.rutmiit.demo.cosmosapicontract.exception.ResourceNotFoundException;
import edu.rutmiit.demo.demorest.config.RabbitMQConfig;
import edu.rutmiit.demo.demorest.storage.InMemoryStorage;
import edu.rutmiit.demo.events.MissionCreatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

@Service
public class MissionService {

    private final InMemoryStorage storage;
    private final AstronautService astronautService;
    private final RabbitTemplate rabbitTemplate;

    public MissionService(InMemoryStorage storage,
                          AstronautService astronautService,
                          RabbitTemplate rabbitTemplate) {
        this.storage = storage;
        this.astronautService = astronautService;
        this.rabbitTemplate = rabbitTemplate;
    }

    public MissionResponse findById(Long id) {
        MissionResponse mission = storage.missions.get(id);
        if (mission == null) {
            throw new ResourceNotFoundException("Mission", id);
        }
        return mission;
    }

    public PagedResponse<MissionResponse> findAll(Long astronautId, int page, int size) {

        Stream<MissionResponse> stream = storage.missions.values().stream()
                .sorted((m1, m2) -> m1.getId().compareTo(m2.getId()));

        if (astronautId != null) {
            stream = stream.filter(m ->
                    m.getCommander() != null &&
                            m.getCommander().getId().equals(astronautId));
        }

        List<MissionResponse> all = stream.toList();
        int total = all.size();
        int from = page * size;
        int to = Math.min(from + size, total);

        List<MissionResponse> content =
                from >= total ? List.of() : all.subList(from, to);

        int pages = (int) Math.ceil((double) total / size);

        return new PagedResponse<>(content, page, size, total, pages, page >= pages - 1);
    }

    public MissionResponse create(MissionRequest request) {
        validateMissionCode(request.missionCode(), null);

        AstronautResponse commander =
                astronautService.findById(request.commanderId());

        long id = storage.missionSequence.incrementAndGet();
        MissionResponse mission = new MissionResponse(
                id,
                request.name(),
                request.missionCode(),
                commander,
                LocalDateTime.now()
        );

        storage.missions.put(id, mission);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.COSMOS_EXCHANGE,
                RabbitMQConfig.ROUTING_KEY_MISSION_CREATED,
                new MissionCreatedEvent(
                        id,
                        request.name(),
                        request.missionCode(),
                        request.commanderId(),
                        astronautService.findById(request.commanderId()).getFirstName() + " " +
                                astronautService.findById(request.commanderId()).getLastName()
                ));
        return mission;
    }


    public MissionResponse update(Long id, UpdateMissionRequest request) {
        MissionResponse existing = findById(id);

        MissionResponse updated = new MissionResponse(
                existing.getId(),
                request.name(),
                request.missionCode(),
                existing.getCommander(), // предположим, что командир не меняется через UpdateMissionRequest
                existing.getCreatedAt()
        );

        storage.missions.put(id, updated);

        return updated;
    }

    public void delete(Long id) {
        findById(id);
        storage.missions.remove(id);
    }

    public void deleteMissionsByAstronaut(Long astronautId) {
        storage.missions.values().removeIf(m ->
                m.getCommander() != null &&
                        m.getCommander().getId().equals(astronautId));
    }

    private void validateMissionCode(String code, Long currentId) {
        storage.missions.values().stream()
                .filter(m -> m.getMissionCode().equalsIgnoreCase(code))
                .filter(m -> !m.getId().equals(currentId))
                .findAny()
                .ifPresent(m -> {
                    throw new MissionCodeAlreadyExistsException(code);
                });
    }
}
