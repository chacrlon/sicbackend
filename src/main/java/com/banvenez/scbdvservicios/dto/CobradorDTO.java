package com.banvenez.scbdvservicios.dto;
import java.sql.Time;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;


@Data
public class CobradorDTO {
    private Long collector_id;
    private String collector_name;
    private Time start_time;
    private Time final_time;
    private String status;
    private int priority;

    // Campo para frontend (string)
    private String collection_type;

    // Campo para base de datos (número)
    @JsonIgnore
    public Integer getCollectionTypeNumber() {
        if ("BLOQUEO_POR_CUENTA".equalsIgnoreCase(collection_type)) {
            return 1;
        } else if ("BLOQUEO_POR_CLIENTE".equalsIgnoreCase(collection_type)) {
            return 2;
        }

        try {
            // Si ya viene como número, convertirlo
            return Integer.parseInt(collection_type);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @JsonIgnore
    public void setCollectionTypeFromNumber(Integer number) {
        if (number == null) {
            this.collection_type = null;
        } else if (number == 1) {
            this.collection_type = "BLOQUEO_POR_CUENTA";
        } else if (number == 2) {
            this.collection_type = "BLOQUEO_POR_CLIENTE";
        } else {
            this.collection_type = String.valueOf(number);
        }
    }
}