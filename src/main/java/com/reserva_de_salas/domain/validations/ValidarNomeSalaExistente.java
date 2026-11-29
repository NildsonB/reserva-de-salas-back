package com.reserva_de_salas.domain.validations;

import com.reserva_de_salas.domain.dto.SalaDto;
import com.reserva_de_salas.domain.exception.ValidacaoException;
import com.reserva_de_salas.domain.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarNomeSalaExistente implements ValidarSala {

    @Autowired
    private SalaRepository salaRepository;

    public void validar(SalaDto dto){
        if(salaRepository.findByNomeEqualsIgnoreCase(dto.nome())){
            throw new ValidacaoException("Já existe uma sala com esse nome.");
        }
    }
}
