package com.hexa.citasmedicas.Aplication.Ports.In;

import com.hexa.citasmedicas.Dominio.Model.Usuario;

public interface RegistrarUsuarioUseCase {
    Usuario registrar(Usuario usuario);
    Usuario obtenerPorEmail(String email);
}
