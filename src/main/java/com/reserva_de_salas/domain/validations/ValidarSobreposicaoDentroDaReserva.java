package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.dto.ReservaDto;
import com.reserva_de_salas.domain.exception.ValidacaoException;
import com.reserva_de_salas.domain.model.StatusReserva;
import com.reserva_de_salas.domain.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarSobreposicaoDentroDaReserva implements ValidarReserva{

    @Autowired
    private ReservaRepository reservaRepository;

    public void validar(ReservaDto dto) {
        boolean sobreposicaoInterna = reservaRepository.existeConflitoDentroDaReserva(dto.inicio(), dto.fim(), StatusReserva.ATIVA, dto.sala().getId());
        if(sobreposicaoInterna) {
            throw new ValidacaoException("Existe uma reserva dentro desse intervalo.");
        }
    }
}
