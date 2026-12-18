package com.reserva_de_salas.domain.service;

import com.reserva_de_salas.domain.dto.ListarSalaDto;
import com.reserva_de_salas.domain.dto.SalaDto;
import com.reserva_de_salas.domain.model.Sala;
import com.reserva_de_salas.domain.repository.SalaRepository;
import com.reserva_de_salas.domain.validations.ValidarSala;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class SalaService {

    @Autowired
    private SalaRepository repository;

    @Autowired
    private List<ValidarSala> validar;

    @Transactional(readOnly = true)
    public Page<ListarSalaDto> listarSalas(String nome, Pageable pageable) {
        boolean semFiltro = nome == null || nome.isEmpty();
        Page<Sala> salaPage = semFiltro
                ? repository.findAll(pageable)
                : repository.findByNomeContainingIgnoreCase(nome, pageable);
        return salaPage.map(this::converteParaDto);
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

    private ListarSalaDto converteParaDto(Sala sala){
        return new ListarSalaDto(sala.getId(), sala.getNome(), sala.getCapacidade(), sala.isAtiva());
    }
}
