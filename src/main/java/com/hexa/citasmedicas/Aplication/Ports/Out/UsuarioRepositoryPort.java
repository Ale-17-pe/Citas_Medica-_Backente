package com.hexa.citasmedicas.Aplication.Ports.Out;

import com.hexa.citasmedicas.Dominio.Model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepositoryPort {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> obtenerPorEmail(String email);
    Optional<Usuario> obtenerPorId(Long id);
    List<Usuario> listar();
    void eliminar(Long id);
}
