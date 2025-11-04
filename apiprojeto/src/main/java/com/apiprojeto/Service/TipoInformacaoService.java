package com.apiprojeto.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apiprojeto.Entity.TipoInformacao;
import com.apiprojeto.Repository.TipoInformacaoRepository;

@Service
public class TipoInformacaoService {

    @Autowired
    private final TipoInformacaoRepository tipoInformacaoRepository;

    public TipoInformacaoService(TipoInformacaoRepository tipoInformacaoRepository) {
        this.tipoInformacaoRepository = tipoInformacaoRepository;
    }

    public List<TipoInformacao> buscarTodasTipoInformacoes() {
        return tipoInformacaoRepository.findAll();
    }

    public TipoInformacao buscarTipoInformacaoPorId(Long id) {
        Optional<TipoInformacao> tipoInformacao = tipoInformacaoRepository.findById(id);
        return tipoInformacao.orElse(null);
    }

    public TipoInformacao salvarTipoInformacoes(TipoInformacao atTipoInformacao) {
        return tipoInformacaoRepository.save(atTipoInformacao);
    }

    public TipoInformacao atualizarTipoInformacoes(Long id, TipoInformacao atTipoInformacao) {
        Optional<TipoInformacao> exeTipoInformacao = tipoInformacaoRepository.findById(id);
        if (exeTipoInformacao.isPresent()) {
            atTipoInformacao.setId(id);
            return tipoInformacaoRepository.save(atTipoInformacao);
        } else {
            return null;
        }
    }

    public Boolean apagarTipoInformacoes(Long id) {
        Optional<TipoInformacao> exeTipoInformacao = tipoInformacaoRepository.findById(id);
        if (exeTipoInformacao.isPresent()) {
            tipoInformacaoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
