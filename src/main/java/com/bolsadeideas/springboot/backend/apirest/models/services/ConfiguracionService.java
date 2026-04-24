package com.bolsadeideas.springboot.backend.apirest.models.services;

import com.banvenez.scbdvservicios.dto.ConfiguracionDTO;
import com.banvenez.scbdvservicios.dto.PageResponse;
import com.bolsadeideas.springboot.backend.apirest.models.dao.SicDao;
import com.bolsadeideas.springboot.backend.apirest.models.entity.ResponseModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ConfiguracionService {
    @Autowired
    SicDao sicDao;

    public ResponseModel insertarConfiguracion(ConfiguracionDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Begin insertarConfiguracion en el Service=>{}", datos.toString());
        if ((datos.getModulo() != null && !datos.getModulo().isEmpty())
                && (datos.getDescValor() != null && !datos.getDescValor().isEmpty())
                && (datos.getValor() != null && !datos.getValor().isEmpty())
                && (datos.getTipoValor() != null && !datos.getTipoValor().isEmpty())
                && (datos.getLongitud() != null)) {
            responseModel = sicDao.insertarConfiguracion(datos);
        } else {
            log.info("insertarConfiguracion: Datos no validos o en null");
            responseModel.setCode(9999);
            responseModel.setStatus(204);
            responseModel.setMessage("Datos no validos o en null");
        }
        return responseModel;
    }
    
    public ResponseModel mostrarTodasConfiguraciones(String descValor) {
        return sicDao.mostrarTodasConfiguraciones(descValor);
    }

    public ResponseModel actualizarConfiguracion(ConfiguracionDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Actualizando configuracion en el Service => {}", datos.toString());
        if ((datos.getId() != null)
                && (datos.getModulo() != null && !datos.getModulo().isEmpty())
                && (datos.getDescValor() != null && !datos.getDescValor().isEmpty())
                && (datos.getValor() != null && !datos.getValor().isEmpty())
                && (datos.getTipoValor() != null && !datos.getTipoValor().isEmpty())
                && (datos.getLongitud() != null)) {
            responseModel = sicDao.actualizarConfiguracion(datos);
        } else {
            log.info("Datos no válidos o nulos para la actualización de la configuración");
            responseModel.setCode(9999);
            responseModel.setStatus(204);
            responseModel.setMessage("Datos no válidos o nulos para la actualización de la configuración");
        }
        return responseModel;
    }

    public ResponseModel eliminarConfiguracion(ConfiguracionDTO datos) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Begin eliminarConfiguracion en el Service=>{}", datos.toString());
        if (datos.getId() != null) {
            responseModel = sicDao.eliminarConfiguracion(datos);
        } else {
            log.info("eliminarConfiguracion: Datos no validos o en null");
            responseModel.setCode(9999);
            responseModel.setStatus(204);
            responseModel.setMessage("Datos no validos o en null");
        }
        return responseModel;
    }
    
    public ResponseModel obtenerConfiguracionPorId(Long id) {
        return sicDao.obtenerConfiguracionPorId(id);
    }

    public ResponseModel buscarPorModulo(String modulo) {
        ResponseModel responseModel = new ResponseModel();
        log.info("Buscando configuración por módulo: {}", modulo);
        if (modulo != null && !modulo.isEmpty()) {
            responseModel = sicDao.buscarPorModulo(modulo);
        } else {
            log.info("buscarPorModulo: Módulo no válido");
            responseModel.setCode(9999);
            responseModel.setStatus(204);
            responseModel.setMessage("Módulo no válido");
        }
        return responseModel;
    }
    
    public PageResponse buscarConfiguracionesPaginado(String descValor, String modulo, int page, int pageSize) {
        return sicDao.buscarConfiguracionesPaginado(descValor, modulo, page, pageSize);
    }
    
}