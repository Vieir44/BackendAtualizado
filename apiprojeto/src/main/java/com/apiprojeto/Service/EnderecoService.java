package com.apiprojeto.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apiprojeto.Entity.Endereco;
import com.apiprojeto.Repository.EnderecoRepository;

@Service
public class EnderecoService {

    @Autowired
    private final EnderecoRepository enderecoRepository;

    public EnderecoService(EnderecoRepository enderecoRepository) {
        this.enderecoRepository = enderecoRepository;
    }

    public List<Endereco> buscarTodosEnderecos() {
        return enderecoRepository.findAll();
    }

    public Endereco buscarEnderecosPorId(Long id) {
        Optional<Endereco> endereco = enderecoRepository.findById(id);
        return endereco.orElse(null);
    }

    public Endereco salvarEnderecos(Endereco atEndereco) {
        return enderecoRepository.save(atEndereco);
    }

    public Endereco atualizarEnderecos(Long id, Endereco atEndereco) {
        Optional<Endereco> exeEndereco = enderecoRepository.findById(id);
        if (exeEndereco.isPresent()) {
            atEndereco.setId(id);
            return enderecoRepository.save(atEndereco);
        } else {
            return null;
        }
    }

    public Boolean apagarEnderecos(Long id) {
        Optional<Endereco> exeEndereco = enderecoRepository.findById(id);
        if (exeEndereco.isPresent()) {
            enderecoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
