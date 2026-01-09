package com.hexa.citasmedicas.Dominio.Service;

import com.hexa.citasmedicas.Aplication.Ports.In.RegistrarUsuarioUseCase;
import com.hexa.citasmedicas.Aplication.Ports.Out.UsuarioRepositoryPort;
import com.hexa.citasmedicas.Dominio.Model.Usuario;
import com.hexa.citasmedicas.Dominio.Model.Paciente;
import com.hexa.citasmedicas.Dominio.Enum.Role;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UsuarioService implements RegistrarUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final PacienteService pacienteService; // ✅ usamos el servicio de pacientes

    public UsuarioService(UsuarioRepositoryPort usuarioRepositoryPort,
                          PacienteService pacienteService) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
        this.pacienteService = pacienteService;
    }

    @Override
    public Usuario registrar(Usuario usuario) {


        System.out.println("🔧 SERVICE - Registrando usuario:");
        System.out.println("  - Nombre: " + usuario.getNombre());
        System.out.println("  - DNI: " + usuario.getDni());
        System.out.println("  - Email: " + usuario.getEmail());
        System.out.println("  - Role: " + usuario.getRole());

        // Validar que el DNI no sea nulo
        if (usuario.getDni() == null) {
            System.err.println("❌ SERVICE ERROR: DNI es NULL en la entidad Usuario");
            throw new IllegalArgumentException("El DNI no puede ser nulo");
        }

        // 🔹 1. Validar duplicado
        Optional<Usuario> existente = usuarioRepositoryPort.obtenerPorEmail(usuario.getEmail());
        if (existente.isPresent()) {
            throw new IllegalStateException("El email ya está registrado.");
        }

        // 🔹 2. Encriptar contraseña
        String hashedPassword = BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt());
        usuario.setPassword(hashedPassword);

        // 🔹 3. Guardar usuario
        System.out.println("💾 Guardando usuario en repository...");
        Usuario nuevoUsuario = usuarioRepositoryPort.guardar(usuario);
        System.out.println("✅ Usuario guardado con ID: " + nuevoUsuario.getId());

        // 🔹 4. Si es PACIENTE, crear automáticamente un registro en pacientes
        if (usuario.getRole() == Role.PACIENTE) {
            System.out.println("👥 Creando paciente asociado...");
            Paciente paciente = new Paciente();
            paciente.setNombre(usuario.getNombre());
            paciente.setDni(usuario.getDni());
            paciente.setEmail(usuario.getEmail());
            paciente.setUsuario(nuevoUsuario);

            System.out.println("  - Paciente a crear:");
            System.out.println("    * Nombre: " + paciente.getNombre());
            System.out.println("    * DNI: " + paciente.getDni());
            System.out.println("    * Email: " + paciente.getEmail());

            pacienteService.registrar(paciente);
            System.out.println("✅ Paciente creado exitosamente");
        }


        return nuevoUsuario;
    }

    @Override
    public Usuario obtenerPorEmail(String email) {
        Usuario usuario = usuarioRepositoryPort.obtenerPorEmail(email).orElse(null);
        if (usuario != null) {
            System.out.println("🔍 Usuario encontrado: " + usuario.getEmail());
            System.out.println("  - Role: " + usuario.getRole());
            System.out.println("  - Paciente: " + (usuario.getPaciente() != null ? "SÍ" : "NO"));
            if (usuario.getPaciente() != null) {
                System.out.println("  - Paciente ID: " + usuario.getPaciente().getId());
            }
        }
        return usuario;
    }
}
