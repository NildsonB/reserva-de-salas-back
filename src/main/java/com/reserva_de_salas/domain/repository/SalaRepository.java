package com.reserva_de_salas.domain.repository;

import com.reserva_de_salas.domain.model.Sala;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SalaRepository extends JpaRepository<Sala, UUID> {

    Page<Sala> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

    boolean findByNomeEqualsIgnoreCase(String nome);
}
