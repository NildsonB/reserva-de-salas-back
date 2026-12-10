package com.reserva_de_salas.domain.controller;

import com.reserva_de_salas.domain.dto.ListarReservasDto;
import com.reserva_de_salas.domain.dto.ReservaDto;
import com.reserva_de_salas.domain.exception.ValidacaoException;
import com.reserva_de_salas.domain.service.ReservaService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservas;

    @GetMapping
    public ResponseEntity<Page<ListarReservasDto>> listarReservas(@RequestParam(required = false) String nomeSala,
                                                                  @RequestParam(required = false) String nomeUsuario,
                                                                  @RequestParam(required = false) LocalTime inicio,
                                                                  @RequestParam(required = false) LocalTime fim,
                                                                  Pageable pageable) {
        return new ResponseEntity<>(reservas.listarReservas(nomeSala, nomeUsuario, inicio, fim ,pageable), HttpStatus.OK);
    }

    @PostMapping
    @Transactional
    public ResponseEntity<String> reservarSala(@Valid @RequestBody ReservaDto dto) {
        try {
            reservas.reservarSala(dto);
            return ResponseEntity.status(HttpStatus.OK).body("Sala reservada com sucesso!");
        } catch (ValidacaoException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<String> atualizarReserva(@PathVariable UUID id, @Valid @RequestBody ReservaDto dto) {
        try {
            reservas.atualizarReserva(id, dto);
            return ResponseEntity.status(HttpStatus.OK).body("Reserva atualizada com sucesso!");
        } catch (ValidacaoException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/cancelar/{id}")
    @Transactional
    public ResponseEntity<String> cancelarReserva(@Valid @PathVariable UUID id) {
        try {
            reservas.cancelarReserva(id);
            return ResponseEntity.status(HttpStatus.OK).body("Reserva cancelada.");
        } catch (ValidacaoException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<String> fecharReserva(@PathVariable UUID id) {
        try {
            reservas.fecharReserva(id);
            return ResponseEntity.status(HttpStatus.OK).body("Reserva fechada com sucesso!");
        } catch (ValidacaoException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

}
