package com.sandoval.Api_Blog.model.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntradaDiarioRequest {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 150, message = "El título no puede superar los 150 caracteres")
    private String titulo;

    @NotBlank(message = "El contenido es obligatorio")
    private String contenido;

    @Size(max = 50, message = "El estado de ánimo no puede superar los 50 caracteres")
    private String estadoAnimo;

    private boolean favorita;
}
