package com.proyecto.usuario.service;

import com.proyecto.usuario.dto.UsuarioDTO;
import com.proyecto.usuario.entity.Usuario;
import com.proyecto.usuario.exception.ResourceNotFoundException;
import com.proyecto.usuario.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioServiceImpl.class);

    private final UsuarioRepository usuarioRepository;

    @Autowired
    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // ─── Mappers ─────────────────────────────────────────────

    /** Convierte Entity → DTO */
    private UsuarioDTO toDTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setClave(usuario.getClave());
        dto.setEmail(usuario.getEmail());
        dto.setEstado(usuario.getEstado());
        return dto;
    }

    /** Convierte DTO → Entity */
    private Usuario toEntity(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setClave(dto.getClave());
        usuario.setEmail(dto.getEmail());
        usuario.setEstado(dto.getEstado() != null ? dto.getEstado() : true);
        return usuario;
    }

    // ─── CRUD Operations ─────────────────────────────────────

    @Override
    public UsuarioDTO crearUsuario(UsuarioDTO dto) {
        log.info("Creando usuario con email: {}", dto.getEmail());

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException(
                "Ya existe un usuario registrado con el email: " + dto.getEmail()
            );
        }

        Usuario usuario = toEntity(dto);
        Usuario guardado = usuarioRepository.save(usuario);
        log.info("Usuario creado con ID: {}", guardado.getId());
        return toDTO(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioDTO> listarUsuarios() {
        log.info("Listando todos los usuarios");
        return usuarioRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioDTO obtenerUsuarioPorId(Long id) {
        log.info("Buscando usuario con ID: {}", id);
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Usuario no encontrado con ID: " + id
                ));
        return toDTO(usuario);
    }

    @Override
    public UsuarioDTO actualizarUsuario(Long id, UsuarioDTO dto) {
        log.info("Actualizando usuario con ID: {}", id);

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Usuario no encontrado con ID: " + id
                ));

        if (usuarioRepository.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new IllegalArgumentException(
                "El email '" + dto.getEmail() + "' ya está en uso por otro usuario."
            );
        }

        usuario.setNombre(dto.getNombre());
        usuario.setClave(dto.getClave());
        usuario.setEmail(dto.getEmail());
        if (dto.getEstado() != null) {
            usuario.setEstado(dto.getEstado());
        }

        Usuario actualizado = usuarioRepository.save(usuario);
        log.info("Usuario actualizado: {}", actualizado.getId());
        return toDTO(actualizado);
    }

    @Override
    public void eliminarUsuario(Long id) {
        log.info("Eliminando usuario con ID: {}", id);

        if (!usuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                "No se puede eliminar: Usuario no encontrado con ID: " + id
            );
        }

        usuarioRepository.deleteById(id);
        log.info("Usuario con ID {} eliminado correctamente", id);
    }
}
