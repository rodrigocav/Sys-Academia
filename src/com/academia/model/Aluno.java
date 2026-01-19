package com.academia.model;

import java.time.LocalDate;

public class Aluno {
    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private LocalDate dataNasc;

    public Aluno() {
    }

    // CONSTRUTOR COMPLETO
    public Aluno(Long id, String nome, String cpf, String email, LocalDate dataNasc) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.dataNasc = dataNasc;
    }

    // --- GETTERS E SETTERS ---

    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getdataNasc() { return dataNasc; }
    public void setdataNasc(LocalDate dataNasc) { this.dataNasc = dataNasc; }


    @Override
    public String toString() {
        return this.nome;
    }
}