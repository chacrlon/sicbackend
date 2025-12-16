package com.banvenez.scbdvservicios.dto;

import lombok.Data;

@Data
public class ConfiguracionDTO {

    private Long id;
    private String modulo;
    private String descValor;
    private String valor;
    private String tipoValor;
    private Integer longitud;

}