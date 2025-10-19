package com.reply.assinaturas.assinatura_service_solution.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import  com.reply.assinaturas.assinatura_service_solution.model.OutboxMessage;
import java.util.List;

public interface OutboxRepository extends JpaRepository<OutboxMessage, Long> {
    List<OutboxMessage> findByProcessedFalseOrderByCreatedAtAsc();
}
