package com.proyecto.usuario.entity;

import io.swagger.v3.oas.annotations.media.Schema;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
@Table(name = "usuarios", uniqueConstraints = {
    @UniqueConstraint(columnNames = "email", name = "uk_usuario_email")
})
@Schema(description = "Entidad que representa un Usuario en el sistema")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @Schema(description = "ID único del usuario", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(name = "nombre", nullable = false, length = 100)
    @Schema(description = "Nombre completo del usuario", example = "Juan Pérez")
    private String nombre;

    @NotBlank(message = "La clave no puede estar vacía")
    @Size(min = 4, max = 255, message = "La clave debe tener al menos 4 caracteres")
    @Column(name = "clave", nullable = false, length = 255)
    @Schema(description = "Clave de acceso del usuario", example = "miClave123")
    private String clave;

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "El email debe tener un formato válido")
    @Column(name = "email", nullable = false, unique = true, length = 150)
    @Schema(description = "Correo electrónico del usuario (único)", example = "juan@correo.com")
    private String email;

    @Column(name = "estado", nullable = false)
    @Schema(description = "Estado activo/inactivo del usuario", example = "true")
    private Boolean estado = true;

    // ─── Constructores ──────────────────────────────────────
    public Usuario() {}

    public Usuario(Long id, String nombre, String clave, String email, Boolean estado) {
        this.id = id;
        this.nombre = nombre;
        this.clave = clave;
        this.email = email;
        this.estado = estado;
    }

    // ─── Getters y Setters ──────────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nombre='" + nombre + "', email='" + email + "', estado=" + estado + "}";
    }
}
