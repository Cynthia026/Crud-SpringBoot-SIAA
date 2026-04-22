package com.example.control_asistencia.service.imp;

import com.example.control_asistencia.entity.Asistencia;
import com.example.control_asistencia.repository.IAsistenciaRepository;
import com.example.control_asistencia.service.IAsistenciaServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AsistenciaService implements IAsistenciaServiceImp {

    @Autowired
    private IAsistenciaRepository repository;


    @Override
    public boolean createDelete(Long id) {
        try {
            if (repository.existsById(id)) {
                repository.deleteById(id);
                return true;
            } else {
                return false; // El ID no existe
            }
        } catch (Exception e) {
            return false; // Hubo un error de base de datos
        }
    }

}