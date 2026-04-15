package br.uniesp.si.isahback.controller;

import br.uniesp.si.isahback.model.Matricula;
import br.uniesp.si.isahback.service.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/matriculas")
@RequiredArgsConstructor
@Slf4j
public class MatriculaController {

    private final MatriculaService matriculaService;

    @GetMapping
    public List<Matricula> listar() {
        log.info("Listando todas as matrículas");
        return matriculaService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Matricula> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(matriculaService.buscarPorId(id));
        } catch (Exception e) {
            log.error("Matrícula não encontrada. ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Matricula> criar(@Valid @RequestBody Matricula matricula) {
        log.info("Criando nova matrícula");
        Matricula salva = matriculaService.salvar(matricula);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(salva.getId()).toUri();
        return ResponseEntity.created(location).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Matricula> atualizar(@PathVariable Long id, @Valid @RequestBody Matricula matricula) {
        try {
            return ResponseEntity.ok(matriculaService.atualizar(id, matricula));
        } catch (Exception e) {
            log.error("Erro ao atualizar matrícula ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            matriculaService.excluir(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Erro ao excluir matrícula ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}
