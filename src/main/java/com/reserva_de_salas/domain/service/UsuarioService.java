package com.reserva_de_salas.domain.service;

import com.reserva_de_salas.domain.dto.CriarUsuarioDto;
import com.reserva_de_salas.domain.dto.ListarUsuarioDto;
import com.reserva_de_salas.domain.dto.PageResponse;
import com.reserva_de_salas.domain.dto.UsuarioDto;
import com.reserva_de_salas.domain.model.Usuario;
import com.reserva_de_salas.domain.repository.UsuarioRepository;
import com.reserva_de_salas.domain.validations.ValidarEmailExistente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ValidarEmailExistente validarEmail;

    @Transactional(readOnly = true)
    public PageResponse<ListarUsuarioDto> listarUsuarios(String nome, Pageable pageable) {
        boolean semFiltro = nome == null || nome.isEmpty();
        Page<Usuario> paginado = semFiltro
                ? usuarioRepository.findAll(pageable)
                : usuarioRepository.findByNomeContainingIgnoreCase(nome.trim(), pageable);
        return PageResponse.para(paginado.map(this::entidadeParaDto));
    }

    public void criarUsuario(CriarUsuarioDto dto) {
        validarEmail.validar(dto);
        Usuario usuario = new Usuario(dto);
        usuarioRepository.save(usuario);
    }

    public void atualizarUsuario(UsuarioDto dto, UUID id) {
        Usuario usuario = usuarioRepository.getReferenceById(id);
        usuario.atualizar(dto);
        usuarioRepository.save(usuario);
    }

    public void deletarUsuario(UUID id) {
        usuarioRepository.deleteById(id);
    }

    private ListarUsuarioDto entidadeParaDto(Usuario usuario) {
        return new ListarUsuarioDto(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }

}
