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

import com.apiprojeto.Entity.TipoInformacao;
import com.apiprojeto.Service.TipoInformacaoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tipoInformacao")
public class TipoInformacaoController {

    private final TipoInformacaoService tipoInformacaoService;

    
    public TipoInformacaoController(TipoInformacaoService tipoInformacaoService) {
        this.tipoInformacaoService = tipoInformacaoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoInformacao> buscarTipoInformacaoPorId(@PathVariable Long id) {
        TipoInformacao tipoInformacao = tipoInformacaoService.buscarTipoInformacaoPorId(id);
        if (tipoInformacao != null) {
            return ResponseEntity.ok(tipoInformacao);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<TipoInformacao>> buscarTodasTipoInformacoes() {
        List<TipoInformacao> tipoInformacoes = tipoInformacaoService.buscarTodasTipoInformacoes();
        return ResponseEntity.ok(tipoInformacoes);
    }

    @PostMapping("/")
    public ResponseEntity<TipoInformacao> criarTipoInformacao(@RequestBody @Valid TipoInformacao tipoInformacao) {
        TipoInformacao novoTipoInformacao = tipoInformacaoService.salvarTipoInformacoes(tipoInformacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTipoInformacao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoInformacao> atualizarTipoInformacoes(@PathVariable Long id, @RequestBody @Valid TipoInformacao tipoInformacao) {
        TipoInformacao tipoInformacaoAtualizado = tipoInformacaoService.atualizarTipoInformacoes(id, tipoInformacao);
        if (tipoInformacaoAtualizado != null) {
            return ResponseEntity.ok(tipoInformacaoAtualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarTipoInformacoes(@PathVariable Long id) {
        boolean deleted = tipoInformacaoService.apagarTipoInformacoes(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
