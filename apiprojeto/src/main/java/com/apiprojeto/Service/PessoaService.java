package com.apiprojeto.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apiprojeto.Entity.Pessoa;
import com.apiprojeto.Repository.PessoaRepository;

@Service
public class PessoaService {

	@Autowired
	private final PessoaRepository pessoaRepository;

	public PessoaService(PessoaRepository pessoaRepository) {
		this.pessoaRepository = pessoaRepository;
	}

	public List<Pessoa> buscarTodasPessoas() {
		return pessoaRepository.findAll();
	}

	public Pessoa buscarPessoasPorId(Long id) {
		Optional<Pessoa> Pessoa = pessoaRepository.findById(id);
		return Pessoa.orElse(null);
	}

	public Pessoa salvarPessoas(Pessoa atPessoa) {
		return pessoaRepository.save(atPessoa);
	}

	public Pessoa atualizarPessoas(Long id, Pessoa atPessoa) {
		Optional<Pessoa> exePessoa = pessoaRepository.findById(id);
		if (exePessoa.isPresent()) {
			atPessoa.setId(id);
			return pessoaRepository.save(atPessoa);
		} else {
			return null;
		}
	}

	public Boolean apagarPessoas(Long id) {
		Optional<Pessoa> exePessoa = pessoaRepository.findById(id);
		if (exePessoa.isPresent()) {
			pessoaRepository.deleteById(id);
			return true;
		}
		return false;
	}
}