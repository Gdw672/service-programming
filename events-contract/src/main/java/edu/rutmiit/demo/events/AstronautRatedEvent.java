package edu.rutmiit.demo.events;

import java.io.Serializable;


public record AstronautRatedEvent(
        Long astronautId,
        Long missionId,
        Integer score,
        String verdict
) implements Serializable {}