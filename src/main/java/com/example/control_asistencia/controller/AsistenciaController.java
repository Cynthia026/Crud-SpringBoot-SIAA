package com.example.control_asistencia.controller;

import com.example.control_asistencia.entity.Asistencia;
import com.example.control_asistencia.service.imp.AsistenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    // Metodo DELETE para dar de baja (Admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.createDelete(id);
        Map<String, String> respuesta = new HashMap<>();

        if (eliminado) {
            respuesta.put("mensaje", "Eliminado correctamente");
            return new ResponseEntity<>(respuesta, HttpStatus.OK); // Código 200
        } else {
            respuesta.put("error", "No se pudo eliminar: El ID no existe o hubo un fallo en el servidor");
            return new ResponseEntity<>(respuesta, HttpStatus.NOT_FOUND); // Código 404
        }
    }

}