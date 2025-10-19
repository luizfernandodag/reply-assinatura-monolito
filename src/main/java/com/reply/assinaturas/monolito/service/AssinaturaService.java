package com.reply.assinaturas.monolito.service;

import com.reply.assinaturas.monolito.model.Assinatura;
import com.reply.assinaturas.monolito.repository.AssinaturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.stereotype.Service;

import java.util.Optional;
import com.reply.assinaturas.monolito.dto.CriarAssinaturaDTO;

@Service
public class AssinaturaService {

    private final AssinaturaRepository repository;

    public AssinaturaService(AssinaturaRepository repository) {
        this.repository = repository;
    }

    public Assinatura criarAssinatura(CriarAssinaturaDTO dto) {
        Assinatura assinatura = new Assinatura(dto.clienteId, dto.plano, "ATIVA");
        return repository.save(assinatura);
    }

    public Optional<Assinatura> consultarStatus(Long id) {
        return repository.findById(id);
    }
}
