package com.reserva_de_salas.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ListarSalaDto(UUID id, @NotBlank String nome, @NotNull Integer capacidade, Boolean ativa) {
}
