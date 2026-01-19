package com.academia.model;

/**
 * @author rodri
 */
public class Plano {
    private Long id;
    private String descricao;
    private Double valor;
    private int duracaoMeses;

    public Plano() {
    }

    public Plano(Long id, String descricao, Double valor, int duracaoMeses) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.duracaoMeses = duracaoMeses;  
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public int getDuracaoMeses() { return duracaoMeses; }
    public void setDuracaoMeses(int duracaoMeses) { this.duracaoMeses = duracaoMeses; }
} 