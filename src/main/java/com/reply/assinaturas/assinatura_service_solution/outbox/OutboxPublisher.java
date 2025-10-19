package com.reply.assinaturas.assinatura_service_solution.outbox;

import com.reply.assinaturas.assinatura_service_solution.model.OutboxMessage;
import com.reply.assinaturas.assinatura_service_solution.repository.OutboxRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class OutboxPublisher {

    private final OutboxRepository repo;
    private final KafkaTemplate<String, String> kafka;

    public OutboxPublisher(OutboxRepository repo, KafkaTemplate<String, String> kafka) {
        this.repo = repo;
        this.kafka = kafka;
    }

    @Scheduled(fixedDelayString = "${outbox.poll-ms:5000}")
    @Transactional // Garante que a atualização do status 'processed' seja atômica
    public void publish() {
        List<OutboxMessage> msgs = repo.findByProcessedFalseOrderByCreatedAtAsc();
        for (OutboxMessage m : msgs) {
            try {
                // Envio síncrono para o Kafka
                kafka.send(m.getType(), m.getPayload()).get(); 
                m.setProcessed(true);
                repo.save(m);
            } catch (Exception e) {
                // Se o envio para o Kafka falhar, não marca como processado.
                // A mensagem será retentada na próxima execução agendada.
                // É crucial ter um log robusto para monitoramento em produção.
                System.err.println("Erro ao publicar mensagem no Kafka: " + e.getMessage());
                // Por exemplo, usando um logger real: log.error("Erro ao publicar mensagem no Kafka", e);
            }
        }
    }
}
