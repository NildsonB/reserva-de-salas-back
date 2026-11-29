package com.reserva_de_salas.domain.repository;

import com.reserva_de_salas.domain.model.Sala;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SalaRepository extends JpaRepository<Sala, UUID> {

    List<Sala> findByNomeContainsIgnoreCase(String nome);

    boolean findByNomeEqualsIgnoreCase(String nome);
}
