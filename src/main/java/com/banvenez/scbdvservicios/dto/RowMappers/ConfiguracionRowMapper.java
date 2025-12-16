package com.banvenez.scbdvservicios.dto.RowMappers;

import org.springframework.jdbc.core.RowMapper;
import com.banvenez.scbdvservicios.dto.ConfiguracionDTO;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConfiguracionRowMapper implements RowMapper<ConfiguracionDTO> {
    @Override
    public ConfiguracionDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        ConfiguracionDTO configuracion = new ConfiguracionDTO();
        configuracion.setId(rs.getLong("id"));
        configuracion.setModulo(rs.getString("modulo"));
        configuracion.setDescValor(rs.getString("desc_valor"));
        configuracion.setValor(rs.getString("valor"));
        configuracion.setTipoValor(rs.getString("tipo_valor"));
        configuracion.setLongitud(rs.getInt("longitud"));
        return configuracion;
    }
}