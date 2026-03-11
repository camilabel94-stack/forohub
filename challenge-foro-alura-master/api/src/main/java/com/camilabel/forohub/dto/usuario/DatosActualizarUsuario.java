package com.camilabel.forohub.dto.usuario;

import com.camilabel.forohub.modelo.Tipo;

public record DatosActualizarUsuario(Long id, String nombre, String email, String contrasena, Tipo tipo) {
}
