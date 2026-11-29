package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.exception.ValidacaoException;
import com.reserva_de_salas.domain.model.Reserva;
import com.reserva_de_salas.domain.model.StatusReserva;
import org.springframework.stereotype.Component;

@Component
public class ValidarReservaAtiva {

    public void validar(Reserva reserva) {
        if(reserva.getStatus() == StatusReserva.CANCELADA){
            throw new ValidacaoException("A reserva já está cancelada.");
        }
    }

}
