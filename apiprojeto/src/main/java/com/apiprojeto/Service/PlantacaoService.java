package com.apiprojeto.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apiprojeto.Entity.Plantacao;
import com.apiprojeto.Repository.PlantacaoRepository;

@Service
public class PlantacaoService {

    @Autowired
    private final PlantacaoRepository plantacaoRepository;

    public PlantacaoService(PlantacaoRepository plantacaoRepository) {
        this.plantacaoRepository = plantacaoRepository;
    }

    public List<Plantacao> buscarTodasPlantacoes() {
        return plantacaoRepository.findAll();
    }

    public Plantacao buscarPlantacoesPorId(Long id) {
        Optional<Plantacao> plantacao = plantacaoRepository.findById(id);
        return plantacao.orElse(null);
    }

    public Plantacao salvarPlantacoes(Plantacao atPlantacao) {
        return plantacaoRepository.save(atPlantacao);
    }

    public Plantacao atualizarPlantacoes(Long id, Plantacao atPlantacao) {
        Optional<Plantacao> exePlantacao = plantacaoRepository.findById(id);
        if (exePlantacao.isPresent()) {
            atPlantacao.setId(id);
            return plantacaoRepository.save(atPlantacao);
        } else {
            return null;
        }
    }

    public Boolean apagarPlantacoes(Long id) {
        Optional<Plantacao> exePlantacao = plantacaoRepository.findById(id);
        if (exePlantacao.isPresent()) {
            plantacaoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
