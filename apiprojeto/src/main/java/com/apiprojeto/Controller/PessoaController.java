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

import com.apiprojeto.Entity.Pessoa; 
import com.apiprojeto.Service.PessoaService; 

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pessoa") // 
public class PessoaController {

    private final PessoaService pessoaService; 

    
    public PessoaController(PessoaService pessoaService) { 
        this.pessoaService = pessoaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> buscarPessoasPorId(@PathVariable Long id) { 
        Pessoa pessoa = pessoaService.buscarPessoasPorId(id);
        if (pessoa != null) {
            return ResponseEntity.ok(pessoa);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<Pessoa>> buscarTodasPessoas() { 
        List<Pessoa> pessoas = pessoaService.buscarTodasPessoas();
        return ResponseEntity.ok(pessoas);
    }

    @PostMapping("/")
    public ResponseEntity<Pessoa> criarPessoa(@RequestBody @Valid Pessoa pessoa) {
        Pessoa novaPessoa = pessoaService.salvarPessoas(pessoa);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaPessoa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pessoa> atualizarPessoas(@PathVariable Long id, @RequestBody @Valid Pessoa pessoa) {
        Pessoa PessoaAtualizada = pessoaService.atualizarPessoas(id, pessoa);
        if (PessoaAtualizada != null) {
            return ResponseEntity.ok(PessoaAtualizada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarPessoas(@PathVariable Long id) { 
        boolean deleted = pessoaService.apagarPessoas(id);
        if (deleted) {
            return ResponseEntity.noContent().build(); 
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
