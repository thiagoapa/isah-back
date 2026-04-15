package br.uniesp.si.isahback.service;

import br.uniesp.si.isahback.model.Aluno;
import br.uniesp.si.isahback.repository.AlunoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public List<Aluno> listar() {
        log.info("Buscando todos os alunos cadastrados");
        return alunoRepository.findAll();
    }

    public Aluno buscarPorId(Long id) {
        log.info("Buscando aluno pelo ID: {}", id);
        return alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Aluno não encontrado com o ID: %d", id)));
    }

    @Transactional
    public Aluno salvar(Aluno aluno) {
        log.info("Salvando novo aluno: {}", aluno.getNome());
        return alunoRepository.save(aluno);
    }

    @Transactional
    public Aluno atualizar(Long id, Aluno aluno) {
        log.info("Atualizando aluno ID: {}", id);
        return alunoRepository.findById(id)
                .map(existente -> {
                    aluno.setId(id);
                    return alunoRepository.save(aluno);
                })
                .orElseThrow(() -> new RuntimeException(String.format("Aluno não encontrado com o ID: %d", id)));
    }

    @Transactional
    public void excluir(Long id) {
        log.info("Excluindo aluno ID: {}", id);
        if (!alunoRepository.existsById(id)) {
            throw new RuntimeException(String.format("Aluno não encontrado com o ID: %d", id));
        }
        alunoRepository.deleteById(id);
    }
}
