package com.proyecto.usuario.service;

import com.proyecto.usuario.dto.UsuarioDTO;

import java.util.List;

/**
 * Interfaz que define los contratos del servicio CRUD de Usuario.
 */
public interface UsuarioService {

    /**
     * Crea un nuevo usuario.
     * @param dto datos del usuario a crear
     * @return DTO del usuario creado con ID asignado
     */
    UsuarioDTO crearUsuario(UsuarioDTO dto);

    /**
     * Obtiene todos los usuarios registrados.
     * @return lista de DTOs de usuarios
     */
    List<UsuarioDTO> listarUsuarios();

    /**
     * Obtiene un usuario por su ID.
     * @param id identificador del usuario
     * @return DTO del usuario encontrado
     */
    UsuarioDTO obtenerUsuarioPorId(Long id);

    /**
     * Actualiza los datos de un usuario existente.
     * @param id  identificador del usuario a actualizar
     * @param dto nuevos datos del usuario
     * @return DTO del usuario actualizado
     */
    UsuarioDTO actualizarUsuario(Long id, UsuarioDTO dto);

    /**
     * Elimina un usuario por su ID.
     * @param id identificador del usuario a eliminar
     */
    void eliminarUsuario(Long id);
}
