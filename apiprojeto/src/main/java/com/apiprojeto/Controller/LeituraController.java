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

import com.apiprojeto.Entity.Leitura;
import com.apiprojeto.Service.LeituraService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/leitura")
public class LeituraController {

    private final LeituraService leituraService;

    
    public LeituraController(LeituraService leituraService) {
        this.leituraService = leituraService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Leitura> buscarLeiturasPorId(@PathVariable Long id) {
        Leitura leitura = leituraService.buscarLeiturasPorId(id);
        if (leitura != null) {
            return ResponseEntity.ok(leitura);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<Leitura>> buscarTodasLeituras() {
        List<Leitura> leituras = leituraService.buscarTodasLeituras();
        return ResponseEntity.ok(leituras);
    }

    @PostMapping("/")
    public ResponseEntity<Leitura> criarLeitura(@RequestBody @Valid Leitura leitura) {
        Leitura novaLeitura = leituraService.salvarLeituras(leitura);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaLeitura);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Leitura> atualizarLeituras(@PathVariable Long id, @RequestBody @Valid Leitura leitura) {
        Leitura leituraAtualizada = leituraService.atualizarLeituras(id, leitura);
        if (leituraAtualizada != null) {
            return ResponseEntity.ok(leituraAtualizada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarLeituras(@PathVariable Long id) {
        boolean deleted = leituraService.apagarLeituras(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
