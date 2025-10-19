package com.reply.assinaturas.assinatura_service_solution.model;



import jakarta.persistence.Column;
import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "assinaturas")
public class Assinatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;
    private String plano;
    private String status; // ATIVA, CANCELADA, PENDENTE
    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao;

    public Assinatura() {}

    public Assinatura(Long clienteId, String plano, String status) {
        this.clienteId = clienteId;
        this.plano = plano;
        this.status = status;
        this.dataCriacao = LocalDateTime.now();
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }   

    public void setId(Long id) {
        this.id = id;
    }


    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
    public void setPlano(String plano) {
        this.plano = plano;
    }


    public Long getId() {
        return id;
    } 
     public Long getClienteId() {
        return clienteId;
    }

     public String getPlano() {
        return plano;
    }


     public String getStatus() {
        return status;
    }

     public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }



}



