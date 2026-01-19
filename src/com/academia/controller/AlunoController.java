package com.academia.controller;

import com.academia.dao.AlunoDAO;
import com.academia.model.Aluno;
import java.util.List;
import java.time.LocalDate; // Importante para lidar com a data de nascimento

public class AlunoController {

    /**
     * Método para cadastrar um aluno. 
     * Agora recebe 4 parâmetros para bater com o que a View envia.
     */
    public void cadastrar(String nome, String cpf, String email, LocalDate dataNasc) {
        // 1. Criamos o objeto Model e preenchemos todos os campos
        Aluno novoAluno = new Aluno(); 
        novoAluno.setNome(nome);
        novoAluno.setCpf(cpf);
        novoAluno.setEmail(email);
        novoAluno.setdataNasc(dataNasc); // Define a data capturada na tela
        
        // 2. Chamamos o DAO para realizar o INSERT no MySQL
        AlunoDAO dao = new AlunoDAO();
        dao.cadastrar(novoAluno); 
        
        // Log de sucesso no console (útil para debug)
        System.out.println("Sucesso: Aluno " + nome + " registrado no banco de dados!");
    }
    
    /**
     * Busca todos os alunos cadastrados no banco de dados através do DAO.
     */
    public List<Aluno> listarTodos() {
        // Criamos o DAO e pedimos a lista atualizada do MySQL
        AlunoDAO dao = new AlunoDAO();
        return dao.listarTodos(); 
    }
    public void excluir(String cpf) {
    AlunoDAO dao = new AlunoDAO();
    dao.excluir(cpf);
}
}