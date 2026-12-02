package com.reserva_de_salas.domain.repository;

import com.reserva_de_salas.domain.model.Reserva;
import com.reserva_de_salas.domain.model.StatusReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public interface ReservaRepository extends JpaRepository<Reserva, UUID> {

    @Query("""
                    SELECT EXISTS(
                        SELECT 1
                        FROM Reserva r
                        WHERE :idSala = r.sala.id
                        AND :inicio >= r.inicio AND :inicio < r.fim
                        AND r.status = :status
                    )
            """)
    boolean existeConflitoNoInicioSemId(LocalTime inicio, StatusReserva status, UUID idSala);

    @Query("""
                    SELECT EXISTS(
                        SELECT 1
                        FROM Reserva r
                        WHERE :idSala = r.sala.id
                        AND :fim > r.inicio AND :fim <= r.fim
                        AND r.status = :status
                    )
            """)
    boolean existeConflitoNoFimSemid(LocalTime fim, StatusReserva status, UUID idSala);

    @Query("""
                    SELECT EXISTS(
                        SELECT 1
                        FROM Reserva r
                        WHERE r.id != :id
                        AND :idSala = r.sala.id
                        AND :inicio >= r.inicio AND :inicio < r.fim
                        AND r.status = ATIVA
                        AND r.id != :id
                    )
            """)
    boolean existeConflitoNoInicioComId(LocalTime inicio, UUID id, StatusReserva status, UUID idSala);

    @Query("""
                    SELECT EXISTS(
                        SELECT 1
                        FROM Reserva r
                        WHERE r.id != :id
                        AND :idSala = r.sala.id
                        AND :fim > r.inicio AND :fim <= r.fim
                        AND r.status = :status
                    )
            """)
    boolean existeConflitoNoFimComId(LocalTime fim, UUID id, StatusReserva status, UUID idSala);

    @Query("""
                    SELECT EXISTS(
                        SELECT 1
                        FROM Reserva r
                        WHERE :idSala = r.sala.id
                        AND :inicio <= r.inicio AND r.fim <= :fim
                        AND r.status = :status
                    )
            """)
    boolean existeConflitoDentroDaReserva(LocalTime inicio, LocalTime fim, StatusReserva status, UUID idSala);

    @Query("""
                    SELECT r FROM Reserva r WHERE r.sala.nome ILIKE %:nome%
            """)
    List<Reserva> encontrarPorNomeDaSala(String nome);

    @Query("""
                    SELECT r FROM Reserva r WHERE r.sala.nome ILIKE %:nome%
                    AND r.inicio >= :horaInicial AND r.fim <= :horaFinal
            """)
    List<Reserva> encontrarPornomeEIntervalo(String nome, LocalTime horaInicial, LocalTime horaFinal);
}
