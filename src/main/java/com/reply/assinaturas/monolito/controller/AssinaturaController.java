package com.reply.assinaturas.monolito.controller;



import com.reply.assinaturas.monolito.dto.CriarAssinaturaDTO;
import com.reply.assinaturas.monolito.model.Assinatura;


import  com.reply.assinaturas.monolito.service.AssinaturaService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assinaturas")
public class AssinaturaController {

    private final AssinaturaService service;

    public AssinaturaController(AssinaturaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Assinatura> criar(@RequestBody CriarAssinaturaDTO dto) {
        var novaAssinatura = service.criarAssinatura(dto);
        return ResponseEntity.ok(novaAssinatura);
    }

    @GetMapping("/{id}/status")
    public ResponseEntity<String> consultarStatus(@PathVariable Long id) {
        return service.consultarStatus(id)
            .map(a -> ResponseEntity.ok(a.getStatus()))
            .orElse(ResponseEntity.notFound().build());
    }
}