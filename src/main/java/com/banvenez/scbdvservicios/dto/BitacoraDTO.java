package com.banvenez.scbdvservicios.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;

@Data
public class BitacoraDTO {
    private Long idAuditoria;
    private String descripcion;
    private String tipoAccion;
    private String usuarioAccion;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss", locale = "es")
    private Date fechaRegistro;
}