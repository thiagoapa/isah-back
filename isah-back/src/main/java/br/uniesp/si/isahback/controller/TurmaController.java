package br.uniesp.si.isahback.controller;

import br.uniesp.si.isahback.model.Turma;
import br.uniesp.si.isahback.service.TurmaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/turmas")
@RequiredArgsConstructor
@Slf4j
public class TurmaController {

    private final TurmaService turmaService;

    @GetMapping
    public List<Turma> listar() {
        log.info("Listando todas as turmas");
        return turmaService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Turma> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(turmaService.buscarPorId(id));
        } catch (Exception e) {
            log.error("Turma não encontrada. ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Turma> criar(@Valid @RequestBody Turma turma) {
        log.info("Criando nova turma: {}", turma.getNome());
        Turma salva = turmaService.salvar(turma);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(salva.getId()).toUri();
        return ResponseEntity.created(location).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Turma> atualizar(@PathVariable Long id, @Valid @RequestBody Turma turma) {
        try {
            return ResponseEntity.ok(turmaService.atualizar(id, turma));
        } catch (Exception e) {
            log.error("Erro ao atualizar turma ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            turmaService.excluir(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Erro ao excluir turma ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}
