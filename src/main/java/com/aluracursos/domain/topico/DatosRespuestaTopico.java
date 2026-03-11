package com.aluracursos.domain.topico;

import java.time.LocalDateTime;

public record DatosRespuestaTopico(
        Long id,
        String titulo,
        String mensaje,
        String autor,
        String nombreCurso,
        LocalDateTime fechaCreacion
) {
    public DatosRespuestaTopico(Topico t) {
        this(t.getId(), t.getTitulo(), t.getMensaje(), t.getAutor(), t.getNombreCurso(), t.getFechaCreacion());
    }
}