package com.reserva_de_salas.domain.dto;

import com.reserva_de_salas.domain.model.Sala;
import com.reserva_de_salas.domain.model.Usuario;
import jakarta.validation.constraints.NotNull;

import java.time.LocalTime;

public record ReservaDto(@NotNull Usuario usuario, @NotNull Sala sala, @NotNull LocalTime inicio, @NotNull LocalTime fim
) {
}
