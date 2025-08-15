package challenge.foro.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record DatosNuevoTopico(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotNull LocalDate fechaDeCreacion,
        @NotNull Boolean estado,
        @NotBlank String autor,
        @NotBlank String curso

) {
}
