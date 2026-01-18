package edu.rutmiit.demo.demorest.storage;

import edu.rutmiit.demo.cosmosapicontract.dto.*;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryStorage {

    public final Map<Long, AstronautResponse> astronauts = new ConcurrentHashMap<>();
    public final Map<Long, MissionResponse> missions = new ConcurrentHashMap<>();

    public final AtomicLong astronautSequence = new AtomicLong();
    public final AtomicLong missionSequence = new AtomicLong();

    @PostConstruct
    public void init() {
        AstronautResponse armstrong =
                new AstronautResponse(astronautSequence.incrementAndGet(),
                        "Neil", "Armstrong", "Commander");

        AstronautResponse gagarin =
                new AstronautResponse(astronautSequence.incrementAndGet(),
                        "Yuri", "Gagarin", "Pilot");

        astronauts.put(armstrong.getId(), armstrong);
        astronauts.put(gagarin.getId(), gagarin);

        missions.put(
                missionSequence.incrementAndGet(),
                new MissionResponse(
                        1L,
                        "Apollo 11",
                        "AP11",
                        armstrong,
                        LocalDateTime.now()
                )
        );
    }
}
