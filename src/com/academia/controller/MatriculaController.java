package com.academia.controller;

import com.academia.dao.MatriculaDAO;
import com.academia.model.Matricula;
import com.academia.model.Aluno;
import com.academia.model.Plano;
import java.time.LocalDate;
import java.util.List;

public class MatriculaController {

    private final MatriculaDAO matriculaDAO;

    public MatriculaController() {
        this.matriculaDAO = new MatriculaDAO();
    }

    /**
     * Realiza a matrícula de um aluno em um plano e salva no banco.
     * Este é o método que a sua TelaMatricula está tentando chamar.
     */
    public void efetuarMatricula(Aluno aluno, Plano plano, LocalDate dataInicio) {
        if (aluno == null || plano == null) {
            throw new IllegalArgumentException("Aluno e Plano devem ser selecionados!");
        }

        // Monta o objeto de modelo
        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setPlano(plano);
        matricula.setDataInicio(dataInicio);
        matricula.setStatus("Ativa");

        // Envia para o DAO gravar no MySQL
        matriculaDAO.efetuarMatricula(matricula);
    }

    /**
     * Retorna todas as matrículas cadastradas no banco (Usado na Listagem).
     */
    public List<Matricula> listarTodas() {
        return matriculaDAO.listarMatriculasCompletas();
    }
}