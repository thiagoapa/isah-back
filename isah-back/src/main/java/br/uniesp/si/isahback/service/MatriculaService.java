package br.uniesp.si.isahback.service;

import br.uniesp.si.isahback.model.Matricula;
import br.uniesp.si.isahback.repository.MatriculaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;

    public List<Matricula> listar() {
        log.info("Buscando todas as matrículas");
        return matriculaRepository.findAll();
    }

    public Matricula buscarPorId(Long id) {
        log.info("Buscando matrícula pelo ID: {}", id);
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Matrícula não encontrada com o ID: %d", id)));
    }

    @Transactional
    public Matricula salvar(Matricula matricula) {
        log.info("Salvando nova matrícula para aluno ID: {}", matricula.getAluno().getId());
        return matriculaRepository.save(matricula);
    }

    @Transactional
    public Matricula atualizar(Long id, Matricula matricula) {
        log.info("Atualizando matrícula ID: {}", id);
        return matriculaRepository.findById(id)
                .map(existente -> {
                    matricula.setId(id);
                    return matriculaRepository.save(matricula);
                })
                .orElseThrow(() -> new RuntimeException(String.format("Matrícula não encontrada com o ID: %d", id)));
    }

    @Transactional
    public void excluir(Long id) {
        log.info("Excluindo matrícula ID: {}", id);
        if (!matriculaRepository.existsById(id)) {
            throw new RuntimeException(String.format("Matrícula não encontrada com o ID: %d", id));
        }
        matriculaRepository.deleteById(id);
    }
}
