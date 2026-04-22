package com.example.control_asistencia.service.imp;
import com.example.control_asistencia.entity.Asistencia;
import com.example.control_asistencia.repository.IAsistenciaRepository;
import com.example.control_asistencia.service.IAsistenciaServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

import com.example.control_asistencia.service.IAsistenciaServiceImp;
import org.springframework.stereotype.Service;

@Service
public class AsistenciaService implements IAsistenciaServiceImp {

    @Autowired
    private IAsistenciaRepository repository;

    // otros métodos...

    @Override
    public Asistencia createPut(Long id, Asistencia asistencia) {
        Optional<Asistencia> data = repository.findById(id);
        if (data.isPresent()) {
            Asistencia a = data.get();
            a.setNombreUsuario(asistencia.getNombreUsuario());
            a.setRol(asistencia.getRol());
            a.setTipo(asistencia.getTipo());
            return repository.save(a);
        }
        return null;
    }

    // otros métodos...
}
