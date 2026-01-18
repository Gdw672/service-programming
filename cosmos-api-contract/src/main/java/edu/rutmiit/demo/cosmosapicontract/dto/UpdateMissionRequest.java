package edu.rutmiit.demo.cosmosapicontract.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Нельзя менять командира, только название и код
public record UpdateMissionRequest(
        @NotBlank(message = "Название миссии не может быть пустым")
        String name,

        @Size(min = 3, max = 20, message = "Код миссии должен содержать от 3 до 20 символов")
        String missionCode
) {}
