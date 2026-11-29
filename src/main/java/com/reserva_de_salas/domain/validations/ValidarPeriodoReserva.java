package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.dto.ReservaDto;
import com.reserva_de_salas.domain.exception.ValidacaoException;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.UUID;

@Component
public class ValidarPeriodoReserva implements ValidarReserva {

    public void validar(ReservaDto dto){
        Duration tempoDeReserva = Duration.between(dto.inicio(), dto.fim());
        Duration tempoMinimo = Duration.ofHours(1);
        int comparacao = tempoDeReserva.compareTo(tempoMinimo);

        if(comparacao < 0){
            throw new ValidacaoException("O tempo mínimo para reserva é de 1H.");
        }

    }
}
