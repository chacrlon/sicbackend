package com.bolsadeideas.springboot.backend.apirest.models.services;

import com.bolsadeideas.springboot.backend.apirest.models.dao.SicDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class SessionService {

    @Autowired
    private SicDao sicDao;

    public boolean registrarSesion(String codUsuario, String sessionToken) {
        Map<String, Object> out = sicDao.registrarSesion(codUsuario, sessionToken);
        return "1000".equals(out.get("COD_RET"));
    }

    public boolean validarSesion(String codUsuario, String sessionToken) {
        Map<String, Object> out = sicDao.validarSesion(codUsuario, sessionToken);
        Object valida = out.get("P_VALIDA");
        return valida != null && Integer.parseInt(valida.toString()) == 1;
    }

    public boolean cerrarSesion(String codUsuario) {
        Map<String, Object> out = sicDao.cerrarSesion(codUsuario);
        return "1000".equals(out.get("COD_RET"));
    }

    public boolean actualizarActividad(String codUsuario) {
        Map<String, Object> out = sicDao.actualizarActividad(codUsuario);
        return "1000".equals(out.get("COD_RET"));
    }
    
    public String getCodUsuarioByToken(String token) {
        return sicDao.obtenerCodUsuarioPorToken(token);
    }
}