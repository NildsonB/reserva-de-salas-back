package com.reserva_de_salas.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AtualizaCadastroSalaDto(@NotBlank String nome, @NotNull Integer capacidade) {
}
