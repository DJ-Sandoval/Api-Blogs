package com.sandoval.Api_Blog.model.dto.response;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class EntradaDiarioResponse {

    private Long id;
    private String titulo;
    private String contenido;
    private String estadoAnimo;
    private boolean favorita;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}
