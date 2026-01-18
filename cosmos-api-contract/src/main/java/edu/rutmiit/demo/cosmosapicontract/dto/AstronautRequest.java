package edu.rutmiit.demo.cosmosapicontract.dto;

import jakarta.validation.constraints.NotBlank;

public record AstronautRequest(
        @NotBlank(message = "Имя астронавта не может быть пустым")
        String firstName,

        @NotBlank(message = "Фамилия астронавта не может быть пустой")
        String lastName,

        @NotBlank(message = "Звание не может быть пустым")
        String rank
) {}
