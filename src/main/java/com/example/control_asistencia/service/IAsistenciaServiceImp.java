package com.example.control_asistencia.service;

import com.example.control_asistencia.entity.Asistencia;
import java.util.List;

public interface IAsistenciaServiceImp {
    List<Asistencia> createGet();
    Asistencia createPost(Asistencia asistencia);
    // Nuevos métodos para Put y Delete
    Asistencia createPut(Long id, Asistencia asistencia);
    boolean createDelete(Long id);
}

