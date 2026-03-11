package com.aluracursos.domain.topico;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "topicos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(of = "id")
public class Topico {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    @Column(unique = true)
    private String mensaje;

    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private String status = "ACTIVO";
    private String autor;
    private String nombreCurso;

    public Topico(DatosRegistroTopico datos) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.autor = datos.autor();
        this.nombreCurso = datos.nombreCurso();
    }
    public String getMensaje() { return mensaje; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getNombreCurso() { return nombreCurso; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public Long getId() { return id; }
    public String getStatus() { return status; }

    public void actualizar(DatosActualizarTopico datos) {
        if (datos.titulo() != null) this.titulo = datos.titulo();
        if (datos.mensaje() != null) this.mensaje = datos.mensaje();
        if (datos.nombreCurso() != null) this.nombreCurso = datos.nombreCurso();
    }
}
