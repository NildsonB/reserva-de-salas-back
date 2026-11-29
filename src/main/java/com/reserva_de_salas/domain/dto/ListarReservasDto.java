package com.reserva_de_salas.domain.dto;

import com.reserva_de_salas.domain.model.Sala;
import com.reserva_de_salas.domain.model.StatusReserva;
import com.reserva_de_salas.domain.model.Usuario;

import java.time.LocalTime;
import java.util.UUID;

public record ListarReservasDto(UUID id, Sala sala, Usuario usuario, LocalTime dataInicio, LocalTime dataFim, StatusReserva status) {
}
