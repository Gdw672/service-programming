package edu.rutmiit.demo.cosmosapicontract.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MissionRequest(
        @NotBlank(message = "Название миссии не может быть пустым")
        String name,

        @Size(min = 3, max = 20, message = "Код миссии должен содержать от 3 до 20 символов")
        String missionCode,

        @NotNull(message = "ID командира не может быть пустым")
        Long commanderId
) {}
