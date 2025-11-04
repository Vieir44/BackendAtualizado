package com.apiprojeto.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apiprojeto.Entity.Sensores;
import com.apiprojeto.Service.SensoresService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/sensores")
public class SensoresController {

    private final SensoresService sensoresService;

    
    public SensoresController(SensoresService sensoresService) {
        this.sensoresService = sensoresService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sensores> buscarSensoresPorId(@PathVariable Long id) {
        Sensores sensores = sensoresService.buscarSensoresPorId(id);
        if (sensores != null) {
            return ResponseEntity.ok(sensores);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<Sensores>> buscarTodasSensores() {
        List<Sensores> sensoresList = sensoresService.buscarTodasSensores();
        return ResponseEntity.ok(sensoresList);
    }

    @PostMapping("/")
    public ResponseEntity<Sensores> criarSensores(@RequestBody @Valid Sensores sensores) {
        Sensores novoSensores = sensoresService.salvarSensores(sensores);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoSensores);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sensores> atualizarSensores(@PathVariable Long id, @RequestBody @Valid Sensores sensores) {
        Sensores sensoresAtualizado = sensoresService.atualizarSensores(id, sensores);
        if (sensoresAtualizado != null) {
            return ResponseEntity.ok(sensoresAtualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarSensores(@PathVariable Long id) {
        boolean deleted = sensoresService.apagarSensores(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
