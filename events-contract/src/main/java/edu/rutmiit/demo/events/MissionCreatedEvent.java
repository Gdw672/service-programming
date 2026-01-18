package edu.rutmiit.demo.events;

import java.io.Serializable;

public record MissionCreatedEvent(
        Long missionId,
        String name,
        String missionCode,
        Long commanderId,
        String commanderFullName
) implements Serializable {}
