package br.uniesp.si.isahback.controller;

import br.uniesp.si.isahback.model.Oficina;
import br.uniesp.si.isahback.service.OficinaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/oficinas")
@RequiredArgsConstructor
@Slf4j
public class OficinaController {

    private final OficinaService oficinaService;

    @GetMapping
    public List<Oficina> listar() {
        log.info("Listando todas as oficinas");
        return oficinaService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Oficina> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(oficinaService.buscarPorId(id));
        } catch (Exception e) {
            log.error("Oficina não encontrada. ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Oficina> criar(@Valid @RequestBody Oficina oficina) {
        log.info("Criando nova oficina: {}", oficina.getNome());
        Oficina salva = oficinaService.salvar(oficina);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(salva.getId()).toUri();
        return ResponseEntity.created(location).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Oficina> atualizar(@PathVariable Long id, @Valid @RequestBody Oficina oficina) {
        try {
            return ResponseEntity.ok(oficinaService.atualizar(id, oficina));
        } catch (Exception e) {
            log.error("Erro ao atualizar oficina ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            oficinaService.excluir(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Erro ao excluir oficina ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}
