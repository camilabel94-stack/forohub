package com.camilabel.forohub.dto.respuesta;

import com.camilabel.forohub.dto.topico.DatosRespuestaTopico;
import com.camilabel.forohub.dto.usuario.DatosRespuestaUsuario;
import com.camilabel.forohub.modelo.Respuesta;

public record DatosRetornoRespuestaId(String mensaje, DatosRespuestaTopico topico, String fechaCreacion, DatosRespuestaUsuario autor, String solucion) {

    public DatosRetornoRespuestaId(Respuesta respuesta) {
        this(respuesta.getMensaje(), new DatosRespuestaTopico(respuesta.getTopico()), respuesta.getFechaCreacion().toString(),
                new DatosRespuestaUsuario(respuesta.getAutor()), respuesta.getSolucion().toString());
    }
}
