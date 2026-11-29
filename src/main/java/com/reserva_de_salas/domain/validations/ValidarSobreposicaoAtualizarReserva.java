package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.dto.ReservaDto;
import com.reserva_de_salas.domain.exception.ValidacaoException;
import com.reserva_de_salas.domain.model.StatusReserva;
import com.reserva_de_salas.domain.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ValidarSobreposicaoAtualizarReserva {

    @Autowired
    private ReservaRepository reservaRepository;

    public void validar(ReservaDto dto, UUID id) {
        StatusReserva statusReserva = StatusReserva.ATIVA;
        UUID idSala = dto.sala().getId();
        boolean inicioExistente = reservaRepository.existeConflitoNoInicioComId(dto.inicio(), id, statusReserva, idSala);
        boolean fimExistente = reservaRepository.existeConflitoNoFimComId(dto.fim(), id, statusReserva, idSala);

        if (inicioExistente) {
            throw new ValidacaoException("O horário de início está chocando com outro horário já reservado.");
        }

        if (fimExistente) {
            throw new ValidacaoException("O horário de fim está chocando com outro horário já reservado.");
        }
    }
}
