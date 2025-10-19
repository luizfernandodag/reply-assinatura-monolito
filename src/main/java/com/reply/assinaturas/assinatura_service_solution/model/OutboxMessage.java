package com.reply.assinaturas.assinatura_service_solution.model;


import jakarta.persistence.Column;
import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "outbox_message")
public class OutboxMessage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String aggregateType;
    private Long aggregateId;
    private String type;
    @Column(columnDefinition = "text")
    private String payload;
    @Column( nullable = false)
    private LocalDateTime createdAt;
    @Column(name = "processed", nullable = false)
    private Boolean processed = false;

    protected OutboxMessage(){}
    public OutboxMessage(String aggregateType, Long aggregateId, String type, String payload) {
        this.aggregateType = aggregateType;
        this.aggregateId = aggregateId;
        this.type = type;
        this.payload = payload;
        this.createdAt = LocalDateTime.now();
    }
    

    public void setProcessed(Boolean processed) {
        this.processed = processed;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public void setAggregateType(String aggregateType) {
        this.aggregateType = aggregateType;
    }

    public void setAggregateId(Long aggregateId) {
        this.aggregateId = aggregateId;
    }

    public void setType(String type) {
        this.type = type;
    }
    public void setPayload(String payload) {
        this.payload = payload;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getAggregateType() {
        return aggregateType;
    }

    public Long getAggregateId() {
        return aggregateId;
    }

    public String getType() {
        return type;
    }
    public String getPayload() {
        return payload;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getProcessed() {
        return processed;
    }

    public OutboxMessage withProcessed(Boolean processed) {
        this.processed = processed;
        return this;
    }

    public OutboxMessage withId(Long id) {
        this.id = id;
        return this;
    }



    
}
