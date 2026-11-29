package com.reserva_de_salas.domain.service;

import com.reserva_de_salas.domain.dto.*;
import com.reserva_de_salas.domain.model.Sala;
import com.reserva_de_salas.domain.repository.SalaRepository;
import com.reserva_de_salas.domain.validations.ValidarCapacidadeSala;
import com.reserva_de_salas.domain.validations.ValidarSala;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SalaService {

    @Autowired
    private SalaRepository repository;

    @Autowired
    private List<ValidarSala> validar;

    public List<ListarSalaDto> listarSalas() {
        List<Sala> salas = repository.findAll();
        return salas.stream()
                .map(s -> new ListarSalaDto(s.getId(), s.getNome(), s.getCapacidade(), s.isAtiva()))
                .toList();
    }

    public List<ListarSalaDto> buscarSalaPorNome(String nome) {
        List<Sala> sala = repository.findByNomeContainsIgnoreCase(nome);
        return sala.stream()
                .map(s -> new ListarSalaDto(s.getId(), s.getNome(), s.getCapacidade(), s.isAtiva()))
                .toList();
    }

    public void cadastrarSala(SalaDto dto){
        validar.forEach(v -> v.validar(dto));
        Sala sala = new Sala(dto);
        repository.save(sala);
    }

    public void atualizarSala(SalaDto dto, UUID id){
        validar.forEach(v -> v.validar(dto));
        Sala sala = repository.getReferenceById(id);
        sala.atualizarDados(dto);
        repository.save(sala);
    }

    public void alterarStatusSala(UUID id){
        Sala sala = repository.getReferenceById(id);
        sala.alterarStatus();
        repository.save(sala);
    }

    public void deletarSala(UUID id) {
        Sala sala = repository.getReferenceById(id);
        repository.delete(sala);
    }
}
