package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.cosmosapicontract.dto.*;
import edu.rutmiit.demo.cosmosapicontract.exception.ResourceNotFoundException;
import edu.rutmiit.demo.demorest.storage.InMemoryStorage;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AstronautService {

    private final InMemoryStorage storage;
    private final MissionService missionService;

    public AstronautService(InMemoryStorage storage, @Lazy MissionService missionService) {
        this.storage = storage;
        this.missionService = missionService;
    }

    public List<AstronautResponse> findAll() {
        return storage.astronauts.values().stream().toList();
    }

    public AstronautResponse findById(Long id) {
        AstronautResponse astronaut = storage.astronauts.get(id);
        if (astronaut == null) {
            throw new ResourceNotFoundException("Astronaut", id);
        }
        return astronaut;
    }

    public AstronautResponse create(AstronautRequest request) {
        long id = storage.astronautSequence.incrementAndGet();
        AstronautResponse astronaut = new AstronautResponse(
                id,
                request.firstName(),
                request.lastName(),
                request.rank()
        );
        storage.astronauts.put(id, astronaut);
        return astronaut;
    }

    public void delete(Long id) {
        findById(id);
        missionService.deleteMissionsByAstronaut(id);
        storage.astronauts.remove(id);
    }

    public AstronautResponse update(Long id, AstronautRequest request) {
        AstronautResponse existing = findById(id);

        AstronautResponse updated = new AstronautResponse(
                existing.getId(),
                request.firstName(),
                request.lastName(),
                request.rank()
        );

        storage.astronauts.put(id, updated);

        return updated;
    }
}
