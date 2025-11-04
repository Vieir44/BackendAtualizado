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

import com.apiprojeto.Entity.Plantacao;
import com.apiprojeto.Service.PlantacaoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/plantacao")
public class PlantacaoController {

    private final PlantacaoService plantacaoService;

    
    public PlantacaoController(PlantacaoService plantacaoService) {
        this.plantacaoService = plantacaoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plantacao> buscarPlantacoesPorId(@PathVariable Long id) {
        Plantacao plantacao = plantacaoService.buscarPlantacoesPorId(id);
        if (plantacao != null) {
            return ResponseEntity.ok(plantacao);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<Plantacao>> buscarTodasPlantacoes() {
        List<Plantacao> plantacoes = plantacaoService.buscarTodasPlantacoes();
        return ResponseEntity.ok(plantacoes);
    }

    @PostMapping("/")
    public ResponseEntity<Plantacao> criarPlantacao(@RequestBody @Valid Plantacao plantacao) {
        Plantacao novaPlantacao = plantacaoService.salvarPlantacoes(plantacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaPlantacao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Plantacao> atualizarPlantacoes(@PathVariable Long id, @RequestBody @Valid Plantacao plantacao) {
        Plantacao plantacaoAtualizada = plantacaoService.atualizarPlantacoes(id, plantacao);
        if (plantacaoAtualizada != null) {
            return ResponseEntity.ok(plantacaoAtualizada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarPlantacoes(@PathVariable Long id) {
        boolean deleted = plantacaoService.apagarPlantacoes(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
