package com.banvenez.scbdvservicios.dto.RowMappers;

import org.springframework.jdbc.core.RowMapper;

import com.banvenez.scbdvservicios.dto.BitacoraDTO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Calendar;

public class BitacoraRowMapper implements RowMapper<BitacoraDTO> {
    @Override
    public BitacoraDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        BitacoraDTO bitacora = new BitacoraDTO();
        bitacora.setIdAuditoria(rs.getLong("ID_AUDITORIA"));
        bitacora.setDescripcion(rs.getString("DESCRIPCION"));
        bitacora.setTipoAccion(rs.getString("TIPO_ACCION"));
        bitacora.setUsuarioAccion(rs.getString("USUARIO_ACCION"));

        String fechaStr = rs.getString("FECHA_REGISTRO");
        if (fechaStr != null) {
            try {
                // Normalizar la cadena: eliminar espacios extra y comas innecesarias
                fechaStr = fechaStr.trim().replaceAll("\\s+", " ");

                // Verificar si contiene AM/PM
                boolean hasAMPM = fechaStr.toUpperCase().contains("AM") || fechaStr.toUpperCase().contains("PM");

                Date date = null;
                if (hasAMPM) {
                    // Formato con AM/PM: dividir la cadena para extraer fecha, hora y AM/PM
                    String[] parts = fechaStr.split(" ");
                    // La parte de la fecha y hora está en los primeros elementos, AM/PM en el último
                    String fechaHoraPart = parts[0] + " " + parts[1]; // Ej: "30/01/2025 15:50:14,312407"
                    String ampm = parts[parts.length - 1]; // "PM" o "AM"

                    // Separar los milisegundos si existen
                    String[] fechaHoraParts = fechaHoraPart.split(",");
                    String fechaHoraSinMs = fechaHoraParts[0]; // "30/01/2025 15:50:14"

                    // Parsear la fecha y hora sin milisegundos junto con AM/PM
                    SimpleDateFormat parser = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss a", Locale.ENGLISH);
                    date = parser.parse(fechaHoraSinMs + " " + ampm);
                } else {
                    // Formato de 24 horas: eliminar milisegundos si existen
                    String fechaHoraSinMs = fechaStr.split(",")[0];
                    SimpleDateFormat parser = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.ENGLISH);
                    date = parser.parse(fechaHoraSinMs);
                }

                // Restar manualmente 4 horas (14,400,000 milisegundos)
                long tiempoAjustado = date.getTime() - (4 * 60 * 60 * 1000);
                date = new Date(tiempoAjustado);

                bitacora.setFechaRegistro(date);
            } catch (ParseException e) {
                System.err.println("Error parsing date: " + fechaStr);
                bitacora.setFechaRegistro(null);
            }
        } else {
            bitacora.setFechaRegistro(null);
        }

        return bitacora;
    }
}