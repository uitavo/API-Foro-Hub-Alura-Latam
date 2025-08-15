package challenge.foro.topico;

import java.time.LocalDate;

public record DatosListarTopico(
        String titulo,
        String mensaje,
        LocalDate fechaDeCreacion,
        Boolean estado,
        String autor,
        String curso
) {

    public DatosListarTopico(Topico topico){
        this(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                topico.getEstado(),
                topico.getAutor(),
                topico.getCurso()
        );
    }
}
