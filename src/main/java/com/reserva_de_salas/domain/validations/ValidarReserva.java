package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.dto.ReservaDto;

import java.util.UUID;

public interface ValidarReserva {

    void validar(ReservaDto dto);
}
