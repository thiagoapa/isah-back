package br.uniesp.si.isahback.service;

import br.uniesp.si.isahback.model.Turma;
import br.uniesp.si.isahback.repository.TurmaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class TurmaService {

    private final TurmaRepository turmaRepository;

    public List<Turma> listar() {
        log.info("Buscando todas as turmas cadastradas");
        return turmaRepository.findAll();
    }

    public Turma buscarPorId(Long id) {
        log.info("Buscando turma pelo ID: {}", id);
        return turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Turma não encontrada com o ID: %d", id)));
    }

    @Transactional
    public Turma salvar(Turma turma) {
        log.info("Salvando nova turma: {}", turma.getNome());
        return turmaRepository.save(turma);
    }

    @Transactional
    public Turma atualizar(Long id, Turma turma) {
        log.info("Atualizando turma ID: {}", id);
        return turmaRepository.findById(id)
                .map(existente -> {
                    turma.setId(id);
                    return turmaRepository.save(turma);
                })
                .orElseThrow(() -> new RuntimeException(String.format("Turma não encontrada com o ID: %d", id)));
    }

    @Transactional
    public void excluir(Long id) {
        log.info("Excluindo turma ID: {}", id);
        if (!turmaRepository.existsById(id)) {
            throw new RuntimeException(String.format("Turma não encontrada com o ID: %d", id));
        }
        turmaRepository.deleteById(id);
    }
}
