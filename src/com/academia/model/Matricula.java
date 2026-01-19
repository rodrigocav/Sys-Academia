package com.academia.model;

import java.time.LocalDate;

/**
 * Classe que representa o vínculo entre um Aluno e um Plano.
 * Faz parte da camada Model do padrão MVC.
 */
public class Matricula {
    
    // Atributos privados (Encapsulamento)
    private Long id;
    private Aluno aluno; // Objeto da classe Aluno
    private Plano plano; // Objeto da classe Plano
    private LocalDate dataInicio;
    private LocalDate dataVencimento;
    private String status;

    // 1. Construtor Vazio (Necessário para flexibilidade e evitar erros de compilação)
    public Matricula() {
    }

    // 2. Construtor Completo
    public Matricula(Long id, Aluno aluno, Plano plano, LocalDate dataInicio) {
        this.id = id;
        this.aluno = aluno;
        this.plano = plano;
        this.dataInicio = dataInicio;
        this.status = "Ativa";
        // Regra de Negócio: Calcula o vencimento para 30 dias após o início
        this.dataVencimento = dataInicio.plusMonths(1);
    }

    // 3. Método solicitado no seu Diagrama UML
    public String montarResumo() {
        return "--- RESUMO DA MATRÍCULA ---\n" +
               "ID: " + this.id + "\n" +
               "Aluno: " + (aluno != null ? aluno.getNome() : "Não definido") + "\n" +
               "Plano: " + (plano != null ? plano.getDescricao() : "Não definido") + "\n" +
               "Valor Mensal: R$ " + (plano != null ? plano.getValor() : "0.00") + "\n" +
               "Vencimento: " + (dataVencimento != null ? dataVencimento : "Não definido") + "\n" +
               "Status: " + this.status;
    }

    // 4. Getters e Setters (Essenciais para o Controller e a View)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Plano getPlano() {
        return plano;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}