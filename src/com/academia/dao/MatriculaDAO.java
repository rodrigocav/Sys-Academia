package com.academia.dao;

import com.academia.factory.ConnectionFactory;
import com.academia.model.Aluno;
import com.academia.model.Matricula;
import com.academia.model.Plano;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe de acesso a dados para a entidade Matricula.
 * Gerencia a persistência de vínculos entre Alunos e Planos.
 */
public class MatriculaDAO {

    /**
     * Insere uma nova matrícula no banco de dados.
     * @param m Objeto Matricula contendo referências de Aluno e Plano.
     */
    public void efetuarMatricula(Matricula m) {
        // SQL focado em chaves estrangeiras (aluno_id e plano_id)
        String sql = "INSERT INTO matriculas (aluno_id, plano_id, data_inicio, status) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = ConnectionFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // É fundamental que os objetos Aluno e Plano tenham IDs vindos do banco
            stmt.setLong(1, m.getAluno().getId()); 
            stmt.setLong(2, m.getPlano().getId());
            stmt.setDate(3, java.sql.Date.valueOf(m.getDataInicio()));
            stmt.setString(4, m.getStatus());
            
            stmt.execute();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar matrícula no MySQL: " + e.getMessage());
        }
    }

    /**
     * Busca todas as matrículas realizando INNER JOIN para obter nomes e descrições.
     * @return Lista de matrículas preenchidas para exibição na JTable.
     */
public List<Matricula> listarMatriculasCompletas() {
    String sql = "SELECT a.nome, p.descricao, m.data_inicio, m.status " +
                 "FROM matriculas m " +
                 "INNER JOIN alunos a ON m.aluno_id = a.id " +
                 "INNER JOIN planos p ON m.plano_id = p.id";
                 
    List<Matricula> lista = new ArrayList<>();
    try (Connection conn = ConnectionFactory.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            Matricula m = new Matricula();
            
            Aluno aluno = new Aluno();
            aluno.setNome(rs.getString("nome"));
            m.setAluno(aluno);
            
            Plano plano = new Plano();
            plano.setDescricao(rs.getString("descricao"));
            m.setPlano(plano);
            
            m.setDataInicio(rs.getDate("data_inicio").toLocalDate());
            m.setStatus(rs.getString("status"));
            lista.add(m);
        }
    } catch (SQLException e) {
        throw new RuntimeException("Erro ao listar matrículas: " + e.getMessage());
    }
    return lista;
}

    /**
     * Busca matrículas filtradas por CPF (Caso queira adicionar filtro futuramente).
     */
    public List<Matricula> buscarPorCpfAluno(String cpf) {
        String sql = "SELECT a.nome, p.descricao, m.data_inicio, m.status " +
                     "FROM matriculas m " +
                     "INNER JOIN alunos a ON m.aluno_id = a.id " +
                     "INNER JOIN planos p ON m.plano_id = p.id " +
                     "WHERE a.cpf = ?";
        
        List<Matricula> lista = new ArrayList<>();
        
        try (Connection conn = ConnectionFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Matricula m = new Matricula();
                
                Aluno aluno = new Aluno();
                aluno.setNome(rs.getString("nome"));
                m.setAluno(aluno);
                
                Plano plano = new Plano();
                plano.setDescricao(rs.getString("descricao"));
                m.setPlano(plano);
                
                m.setDataInicio(rs.getDate("data_inicio").toLocalDate());
                m.setStatus(rs.getString("status"));
                
                lista.add(m);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar por CPF: " + e.getMessage());
        }
        return lista;
    }
}