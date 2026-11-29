package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.dto.ReservaDto;
import com.reserva_de_salas.domain.exception.ValidacaoException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ValidarSalaAtiva implements ValidarReserva {

    public void validar(ReservaDto dto){
        if(!dto.sala().isAtiva()){
            throw new ValidacaoException("A sala deve estar ativa para reservar!");
        }
    }
}
