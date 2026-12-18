package com.reserva_de_salas.domain.service;

import com.reserva_de_salas.domain.dto.ListarReservasDto;
import com.reserva_de_salas.domain.dto.ReservaDto;
import com.reserva_de_salas.domain.model.Reserva;
import com.reserva_de_salas.domain.repository.ReservaRepository;
import com.reserva_de_salas.domain.specs.ReservaSpecs;
import com.reserva_de_salas.domain.validations.ValidarReserva;
import com.reserva_de_salas.domain.validations.ValidarReservaAtiva;
import com.reserva_de_salas.domain.validations.ValidarSobreposicaoAtualizarReserva;
import com.reserva_de_salas.domain.validations.ValidarSobreposicaoNovaReserva;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ReservaService {

    @Autowired
    private ReservaRepository reservas;

    @Autowired
    List<ValidarReserva> validarReserva;

    @Autowired
    ValidarReservaAtiva validarReservaAtiva;

    @Autowired
    ValidarSobreposicaoNovaReserva validarSobreposicaoNovaReserva;

    @Autowired
    ValidarSobreposicaoAtualizarReserva validarSobreposicaoAtualizarReserva;

    @Transactional(readOnly = true)
    public Page<ListarReservasDto> listarReservas(String nomeSala, String nomeUsuario, LocalTime incio, LocalTime fim, Pageable pageable) {
        Specification<Reserva> spec = Specification.allOf(
                ReservaSpecs.contemNomeSala(nomeSala),
                ReservaSpecs.contemNomeUsuario(nomeUsuario),
                ReservaSpecs.contemHoraInicial(incio),
                ReservaSpecs.contemHoraFinal(fim)
        );

        return reservas.findAll(spec, pageable).map(this::converteParaReservaDto);
    }


    public void reservarSala(ReservaDto dto) {
        validarReserva.forEach(v -> v.validar(dto));
        validarSobreposicaoNovaReserva.validar(dto);
        Reserva reserva = new Reserva(dto);
        reservas.save(reserva);
    }


    public void atualizarReserva(UUID id, ReservaDto dto) {
        validarReserva.forEach(validacao -> validacao.validar(dto));
        validarSobreposicaoAtualizarReserva.validar(dto, id);
        Reserva reserva = reservas.getReferenceById(id);
            reserva.atualizar(dto);
            reservas.save(reserva);
    }


    public void cancelarReserva(UUID id) {
        Reserva reserva = reservas.getReferenceById(id);
        validarReservaAtiva.validar(reserva);
        reserva.cancelar();
        reservas.save(reserva);
    }


    public void fecharReserva(UUID id) {
        Reserva reserva = reservas.getReferenceById(id);
        reservas.delete(reserva);
    }

    private ListarReservasDto converteParaReservaDto(Reserva r) {
        return new ListarReservasDto(r.getId(), r.getSala(), r.getUsuario(), r.getInicio(), r.getFim(), r.getStatus());
    }
}
