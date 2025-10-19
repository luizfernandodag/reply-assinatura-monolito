package com.reply.assinaturas.assinatura_service_solution.service;

import com.reply.assinaturas.assinatura_service_solution.model.Assinatura;
import com.reply.assinaturas.assinatura_service_solution.model.OutboxMessage;
import com.reply.assinaturas.assinatura_service_solution.repository.*;
// import com.reply.assinaturas.assinatura_service_solution.repository.AssinaturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
// import com.reply.assinaturas.assinatura_service_solution.dto.criarAssinaturaDTO;

import com.reply.assinaturas.assinatura_service_solution.dto.CriarAssinaturaDTO;
import com.fasterxml.jackson.databind.ObjectMapper;



@Service
public class AssinaturaService {
    private final AssinaturaRepository assinaturaRepo;
    private final OutboxRepository outboxRepo;
    private final ObjectMapper mapper = new ObjectMapper();

    public AssinaturaService(AssinaturaRepository a, OutboxRepository o) {
        this.assinaturaRepo = a;
        this.outboxRepo = o;
    }

    @Transactional
    public Assinatura criarAssinatura(CriarAssinaturaDTO dto) {
        Assinatura assinatura = new Assinatura(dto.getClienteId(), dto.getPlano(), "ATIVA");
        Assinatura saved = assinaturaRepo.save(assinatura);

        // escrever evento no outbox na mesma transação
        try {
            String payload = mapper.writeValueAsString(saved);
            OutboxMessage msg = new OutboxMessage("Assinatura", saved.getId(), "AssinaturaCriada", payload);
            outboxRepo.save(msg);
        } catch (Exception e) {
            // log e rethrow para garantir rollback (nunca swallow)
            throw new RuntimeException(e);
        }
        return saved;
    }

    public String consultarStatus(Long id) {
        return assinaturaRepo.findById(id).map(Assinatura::getStatus).orElse(null);
    }
}