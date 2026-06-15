package com.proyecto.usuario.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "DTO para crear o actualizar un Usuario")
public class UsuarioDTO {

    @Schema(description = "ID del usuario (solo en respuestas)", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Schema(description = "Nombre completo del usuario", example = "Juan Pérez", required = true)
    private String nombre;

    @NotBlank(message = "La clave no puede estar vacía")
    @Size(min = 4, max = 255, message = "La clave debe tener al menos 4 caracteres")
    @Schema(description = "Clave de acceso", example = "miClave123", required = true)
    private String clave;

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "El email debe tener un formato válido")
    @Schema(description = "Correo electrónico único del usuario", example = "juan@correo.com", required = true)
    private String email;

    @Schema(description = "Estado activo/inactivo", example = "true", defaultValue = "true")
    private Boolean estado;

    // ─── Constructores ──────────────────────────────────────
    public UsuarioDTO() {}

    public UsuarioDTO(Long id, String nombre, String clave, String email, Boolean estado) {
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
}
