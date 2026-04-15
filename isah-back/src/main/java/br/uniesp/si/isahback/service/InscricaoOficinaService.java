package br.uniesp.si.isahback.service;

import br.uniesp.si.isahback.model.InscricaoOficina;
import br.uniesp.si.isahback.repository.InscricaoOficinaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class InscricaoOficinaService {

    private final InscricaoOficinaRepository inscricaoRepository;

    public List<InscricaoOficina> listar() {
        log.info("Buscando todas as inscrições de oficina");
        return inscricaoRepository.findAll();
    }

    public InscricaoOficina buscarPorId(Long id) {
        log.info("Buscando inscrição pelo ID: {}", id);
        return inscricaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Inscrição não encontrada com o ID: %d", id)));
    }

    @Transactional
    public InscricaoOficina salvar(InscricaoOficina inscricao) {
        log.info("Salvando nova inscrição para oficina ID: {}", inscricao.getOficina().getId());
        return inscricaoRepository.save(inscricao);
    }

    @Transactional
    public InscricaoOficina atualizar(Long id, InscricaoOficina inscricao) {
        log.info("Atualizando inscrição ID: {}", id);
        return inscricaoRepository.findById(id)
                .map(existente -> {
                    inscricao.setId(id);
                    return inscricaoRepository.save(inscricao);
                })
                .orElseThrow(() -> new RuntimeException(String.format("Inscrição não encontrada com o ID: %d", id)));
    }

    @Transactional
    public void excluir(Long id) {
        log.info("Excluindo inscrição ID: {}", id);
        if (!inscricaoRepository.existsById(id)) {
            throw new RuntimeException(String.format("Inscrição não encontrada com o ID: %d", id));
        }
        inscricaoRepository.deleteById(id);
    }
}
