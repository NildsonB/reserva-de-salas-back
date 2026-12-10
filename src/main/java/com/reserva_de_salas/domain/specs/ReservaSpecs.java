package com.reserva_de_salas.domain.specs;

import com.reserva_de_salas.domain.model.Reserva;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalTime;

public final class ReservaSpecs {

    private ReservaSpecs() {
    }

    public static Specification<Reserva> contemNomeSala(String nomeSala) {
        return (root, query, cb) -> {
            if (nomeSala == null || nomeSala.isBlank()) {
                return cb.conjunction();
            }
            return cb.like(cb.lower(root.get("sala").get("nome")),
                    "%" + nomeSala.toLowerCase().trim() + "%");
        };
    }

    public static Specification<Reserva> contemNomeUsuario(String nomeUsuario) {
        return (root, query, cb) -> {
            if (nomeUsuario == null || nomeUsuario.isBlank()) {
                return cb.conjunction();
            }
            return cb.like(cb.lower(root.get("sala").get("nome")),
                    "%" + nomeUsuario.toLowerCase().trim() + "%");
        };
    }


    public static Specification<Reserva> contemHoraInicial(LocalTime inicial) {
        return (root, query, cb) -> {
            if (inicial == null) {
                return cb.conjunction();
            }
            return cb.greaterThanOrEqualTo(root.get("inicio"), inicial);
        };
    }

    public static Specification<Reserva> contemHoraFinal(LocalTime fim) {
        return (root, query, cb) -> {
            if (fim == null) {
                return cb.conjunction();
            }
            return cb.lessThanOrEqualTo(root.get("fim"), fim);
        };
    }
}
