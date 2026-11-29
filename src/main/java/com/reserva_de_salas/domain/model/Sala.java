package com.reserva_de_salas.domain.model;

import com.reserva_de_salas.domain.dto.AtualizaCadastroSalaDto;
import com.reserva_de_salas.domain.dto.SalaDto;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "salas")
public class Sala {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;
    private String nome;
    private Integer capacidade;
    private boolean ativa;

    public Sala(SalaDto dto) {
        this.nome = dto.nome();
        this.capacidade = dto.capacidade();
        this.ativa = true;
    }

    public Sala() {
    }

    public void atualizarDados(SalaDto dto){
        this.nome = dto.nome();
        this.capacidade = dto.capacidade();
    }

    public void alterarStatus(){
        this.ativa = !ativa;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public boolean isAtiva() {
        return ativa;
    }
}
