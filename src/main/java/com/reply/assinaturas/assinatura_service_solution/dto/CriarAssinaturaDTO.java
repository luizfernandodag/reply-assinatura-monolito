package com.reply.assinaturas.assinatura_service_solution.dto;



public class CriarAssinaturaDTO {
    public Long clienteId;
    public String plano;

    public CriarAssinaturaDTO(Long clienteId, String plano)
    {
        this.clienteId = clienteId;
        this.plano = plano;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
    public void setPlano(String plano) {
        this.plano = plano;
    }
    public Long getClienteId() {
        return clienteId;
    }
    public String getPlano() {
        return plano;
    }
}