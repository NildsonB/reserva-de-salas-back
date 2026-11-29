package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.dto.SalaDto;
import com.reserva_de_salas.domain.exception.ValidacaoException;
import org.springframework.stereotype.Component;

@Component
public class ValidarCapacidadeSala implements ValidarSala {

    public void validar(SalaDto dto){
        if (dto.capacidade() < 1){
            throw new ValidacaoException("A capacidade da sala deve ser maior que 0.");
        }
    }
}
