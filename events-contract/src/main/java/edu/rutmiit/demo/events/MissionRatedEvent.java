package edu.rutmiit.demo.events;

import java.io.Serializable;

public record MissionRatedEvent(
        Long missionId,
        Integer score,
        String conclusion
) implements Serializable {}