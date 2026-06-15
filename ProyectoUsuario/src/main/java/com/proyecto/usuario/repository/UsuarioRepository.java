package com.proyecto.usuario.repository;

import com.proyecto.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su email.
     * @param email correo electrónico del usuario
     * @return Optional con el usuario si existe
     */
    Optional<Usuario> findByEmail(String email);

    /**
     * Verifica si ya existe un usuario con el email dado.
     * @param email correo electrónico a verificar
     * @return true si ya existe, false si no
     */
    boolean existsByEmail(String email);

    /**
     * Verifica si existe otro usuario con el mismo email distinto al ID dado.
     * Útil para validaciones en UPDATE.
     * @param email correo electrónico
     * @param id ID a excluir de la búsqueda
     * @return true si hay conflicto, false si no
     */
    boolean existsByEmailAndIdNot(String email, Long id);
}
