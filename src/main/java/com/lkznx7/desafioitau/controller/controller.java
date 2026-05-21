package com.lkznx7.desafioitau.controller;

import com.lkznx7.desafioitau.Dto.EstatisticaResponse;
import com.lkznx7.desafioitau.Dto.TransacaoRequest;
import com.lkznx7.desafioitau.Dto.TransacaoResponse;
import com.lkznx7.desafioitau.services.TransacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/")
public class Controller {

    private final TransacaoService transacaoService;

    public Controller(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping("/transacao")
    public ResponseEntity<Void> criarTransacao(@RequestBody TransacaoRequest request) {
        Optional<TransacaoResponse> result = transacaoService.criarTransacao(request);
        if (result.isPresent()) {
            return ResponseEntity.status(201).build();
        } else {
            return ResponseEntity.status(422).build();
        }
    }

    @DeleteMapping("/transacao")
    public ResponseEntity<Void> limparTransacoes() {
        transacaoService.limparTodas();
        return ResponseEntity.ok().build();
    }

    @GetMapping("/estatistica")
    public ResponseEntity<EstatisticaResponse> obterEstatisticas() {
        return ResponseEntity.ok(transacaoService.calcularEstatisticas());
    }
}
