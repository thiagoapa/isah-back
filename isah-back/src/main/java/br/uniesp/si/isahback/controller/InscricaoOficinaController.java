package br.uniesp.si.isahback.controller;

import br.uniesp.si.isahback.model.InscricaoOficina;
import br.uniesp.si.isahback.service.InscricaoOficinaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/inscricoes-oficina")
@RequiredArgsConstructor
@Slf4j
public class InscricaoOficinaController {

    private final InscricaoOficinaService inscricaoService;

    @GetMapping
    public List<InscricaoOficina> listar() {
        log.info("Listando todas as inscrições de oficina");
        return inscricaoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<InscricaoOficina> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(inscricaoService.buscarPorId(id));
        } catch (Exception e) {
            log.error("Inscrição não encontrada. ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<InscricaoOficina> criar(@Valid @RequestBody InscricaoOficina inscricao) {
        log.info("Criando nova inscrição de oficina");
        InscricaoOficina salva = inscricaoService.salvar(inscricao);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(salva.getId()).toUri();
        return ResponseEntity.created(location).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InscricaoOficina> atualizar(@PathVariable Long id, @Valid @RequestBody InscricaoOficina inscricao) {
        try {
            return ResponseEntity.ok(inscricaoService.atualizar(id, inscricao));
        } catch (Exception e) {
            log.error("Erro ao atualizar inscrição ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            inscricaoService.excluir(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Erro ao excluir inscrição ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}
