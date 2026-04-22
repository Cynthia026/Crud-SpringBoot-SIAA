package com.example.control_asistencia.controller;

import com.example.control_asistencia.entity.Asistencia;
import com.example.control_asistencia.service.imp.AsistenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
@CrossOrigin(origins = "*")
public class AsistenciaController {

    @Autowired
    private AsistenciaService service;

    @GetMapping
    public List<Asistencia> listar() {
        return service.createGet();
    }

    @PostMapping
    public Asistencia guardar(@RequestBody Asistencia asistencia) {
        return service.createPost(asistencia);
    }
    @PutMapping("/{id}")
    public Asistencia actualizar(@PathVariable Long id, @RequestBody Asistencia asistencia) {
        return service.createPut(id, asistencia);
    }

}