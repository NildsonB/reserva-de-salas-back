package com.reserva_de_salas.domain.model;

import com.reserva_de_salas.domain.dto.ReservaDto;
import jakarta.persistence.*;

import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "reservas")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Version
    private Long versao;
    @ManyToOne(fetch = FetchType.LAZY)
    private Sala sala;
    @ManyToOne(fetch = FetchType.LAZY)
    private Usuario usuario;
    private LocalTime inicio;
    private LocalTime fim;
    @Enumerated(EnumType.STRING)
    private StatusReserva status;

    public Reserva(ReservaDto dto) {
        this.sala = dto.sala();
        this.usuario = dto.usuario();
        this.inicio = dto.inicio();
        this.fim = dto.fim();
        this.status = StatusReserva.ATIVA;
    }

    public Reserva() {
    }

    public void atualizar(ReservaDto dto) {
        this.sala = dto.sala();
        this.usuario = dto.usuario();
        this.inicio = dto.inicio();
        this.fim = dto.fim();
        this.status = StatusReserva.ATIVA;
    }

    public void cancelar() {
        this.status = StatusReserva.CANCELADA;
    }

    public UUID getId() {
        return id;
    }

    public Sala getSala() {
        return sala;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalTime getInicio() {
        return inicio;
    }

    public LocalTime getFim() {
        return fim;
    }

    public StatusReserva getStatus() {
        return status;
    }
}
