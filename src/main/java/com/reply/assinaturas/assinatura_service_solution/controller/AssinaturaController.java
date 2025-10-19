package com.reply.assinaturas.assinatura_service_solution.controller;



import com.reply.assinaturas.assinatura_service_solution.dto.CriarAssinaturaDTO;
import com.reply.assinaturas.assinatura_service_solution.model.Assinatura;


import com.reply.assinaturas.assinatura_service_solution.service.AssinaturaService;
import org.springframework.http.HttpStatus;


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
         String status = service.consultarStatus(id);
    if (status != null) {
        return new ResponseEntity<>(status, HttpStatus.OK);
    } else {
        return new ResponseEntity<>("Assinatura não encontrada", HttpStatus.NOT_FOUND);
    }
    }
}