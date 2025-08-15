package challenge.foro.topico;


import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Optional;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity(name = "topico")
@Table(name = "Topicos")

public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensaje;

    @Column(name = "fecha_de_creacion")
    private LocalDate fechaDeCreacion;

    @Column(name = "estado", nullable = false)
    @NotNull
    private Boolean estado = true;
    private String autor;
    private String curso;

    public Topico(DatosNuevoTopico datosNuevoTopico){
        this.titulo = datosNuevoTopico.titulo();
        this.mensaje = datosNuevoTopico.mensaje();
        this.fechaDeCreacion = datosNuevoTopico.fechaDeCreacion();
        this.estado = true;
        this.autor = datosNuevoTopico.autor();
        this.curso = datosNuevoTopico.curso();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDate getFechaDeCreacion() {
        return fechaDeCreacion;
    }

    public void setFechaDeCreacion(LocalDate fechaDeCreacion) {
        this.fechaDeCreacion = fechaDeCreacion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void actualizarTopico(@Valid DatosActualizarTopico datosActualizarTopico){

            if(datosActualizarTopico.titulo() != null){
                this.titulo = datosActualizarTopico.titulo();
            }
            if(datosActualizarTopico.mensaje() != null){
                this.mensaje = datosActualizarTopico.mensaje();
            }
            if(datosActualizarTopico.fechaDeCreacion() != null){
                this.fechaDeCreacion = datosActualizarTopico.fechaDeCreacion();
            }
            if(datosActualizarTopico.estado() != null){
                this.estado = datosActualizarTopico.estado();
            }
            if(datosActualizarTopico.autor() != null){
                this.autor = datosActualizarTopico.autor();
            }
            if(datosActualizarTopico.curso() != null){
                this.curso = datosActualizarTopico.curso();
            }

    }


}
