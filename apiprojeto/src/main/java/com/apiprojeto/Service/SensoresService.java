package com.apiprojeto.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apiprojeto.Entity.Sensores;
import com.apiprojeto.Repository.SensoresRepository;

@Service
public class SensoresService {

    @Autowired
    private final SensoresRepository sensoresRepository;

    public SensoresService(SensoresRepository sensoresRepository) {
        this.sensoresRepository = sensoresRepository;
    }

    public List<Sensores> buscarTodasSensores() {
        return sensoresRepository.findAll();
    }

    public Sensores buscarSensoresPorId(Long id) {
        Optional<Sensores> sensores = sensoresRepository.findById(id);
        return sensores.orElse(null);
    }

    public Sensores salvarSensores(Sensores atSensores) {
        return sensoresRepository.save(atSensores);
    }

    public Sensores atualizarSensores(Long id, Sensores atSensores) {
        Optional<Sensores> exeSensores = sensoresRepository.findById(id);
        if (exeSensores.isPresent()) {
            atSensores.setId(id);
            return sensoresRepository.save(atSensores);
        } else {
            return null;
        }
    }

    public Boolean apagarSensores(Long id) {
        Optional<Sensores> exeSensores = sensoresRepository.findById(id);
        if (exeSensores.isPresent()) {
            sensoresRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
