package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.dto.ReservaDto;
import com.reserva_de_salas.domain.exception.ValidacaoException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ValidarHorarioInvertido implements ValidarReserva {

    public void validar(ReservaDto dto){
        if(dto.inicio().isAfter(dto.fim())){
            throw new ValidacaoException("O horario final não pode ser anterior ao inicial.");
        }
    }
}
