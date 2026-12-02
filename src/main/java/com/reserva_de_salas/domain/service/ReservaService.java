package com.reserva_de_salas.domain.service;

import com.reserva_de_salas.domain.dto.ListarReservasDto;
import com.reserva_de_salas.domain.dto.ListarUsuarioDto;
import com.reserva_de_salas.domain.dto.ReservaDto;
import com.reserva_de_salas.domain.model.Reserva;
import com.reserva_de_salas.domain.repository.ReservaRepository;
import com.reserva_de_salas.domain.validations.ValidarReserva;
import com.reserva_de_salas.domain.validations.ValidarReservaAtiva;
import com.reserva_de_salas.domain.validations.ValidarSobreposicaoAtualizarReserva;
import com.reserva_de_salas.domain.validations.ValidarSobreposicaoNovaReserva;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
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


    public List<ListarReservasDto> listarReservas() {
        List<Reserva> reservasEncontradas = reservas.findAll();
        return converteParaListaReservaDto(reservasEncontradas);
    }

    public List<ListarReservasDto> listarPorNome(String nome) {
        List<Reserva> reservasEncontradas = reservas.encontrarPorNomeDaSala(nome);
        return converteParaListaReservaDto(reservasEncontradas);
    }

    public List<ListarReservasDto> listarPorNomeEIntervalo(String nome, LocalTime horaInicial, LocalTime horaFinal) {
        List<Reserva> reservasEncontradas = reservas.encontrarPornomeEIntervalo(nome, horaInicial, horaFinal);
        return converteParaListaReservaDto(reservasEncontradas);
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

    private List<ListarReservasDto> converteParaListaReservaDto(List<Reserva> listaReservas) {
        return listaReservas.stream()
                .map(r -> new ListarReservasDto(r.getId(), r.getSala(), r.getUsuario(), r.getInicio(), r.getFim(), r.getStatus()))
                .toList();
    }
}
