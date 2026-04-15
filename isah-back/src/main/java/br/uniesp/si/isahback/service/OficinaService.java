package br.uniesp.si.isahback.service;

import br.uniesp.si.isahback.model.Oficina;
import br.uniesp.si.isahback.repository.OficinaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class OficinaService {

    private final OficinaRepository oficinaRepository;

    public List<Oficina> listar() {
        log.info("Buscando todas as oficinas cadastradas");
        return oficinaRepository.findAll();
    }

    public Oficina buscarPorId(Long id) {
        log.info("Buscando oficina pelo ID: {}", id);
        return oficinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Oficina não encontrada com o ID: %d", id)));
    }

    @Transactional
    public Oficina salvar(Oficina oficina) {
        log.info("Salvando nova oficina: {}", oficina.getNome());
        return oficinaRepository.save(oficina);
    }

    @Transactional
    public Oficina atualizar(Long id, Oficina oficina) {
        log.info("Atualizando oficina ID: {}", id);
        return oficinaRepository.findById(id)
                .map(existente -> {
                    oficina.setId(id);
                    return oficinaRepository.save(oficina);
                })
                .orElseThrow(() -> new RuntimeException(String.format("Oficina não encontrada com o ID: %d", id)));
    }

    @Transactional
    public void excluir(Long id) {
        log.info("Excluindo oficina ID: {}", id);
        if (!oficinaRepository.existsById(id)) {
            throw new RuntimeException(String.format("Oficina não encontrada com o ID: %d", id));
        }
        oficinaRepository.deleteById(id);
    }
}
