package com.academia.dao;

import com.academia.factory.ConnectionFactory;
import com.academia.model.Plano;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável pelo acesso a dados da tabela Planos no MySQL.
 * @author rodri
 */
public class PlanoDAO {

    /**
     * Salva um novo plano no banco de dados.
     */
// Local: src/com/academia/dao/PlanoDAO.java

public void salvar(Plano plano) { // Deve receber o objeto Plano
    String sql = "INSERT INTO planos (descricao, valor, duracao_meses) VALUES (?, ?, ?)";
    
    try (Connection conn = ConnectionFactory.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setString(1, plano.getDescricao());
        stmt.setDouble(2, plano.getValor());
        stmt.setInt(3, plano.getDuracaoMeses());
        
        stmt.execute();
        System.out.println("Plano salvo no banco com sucesso!");
        
    } catch (SQLException e) {
        throw new RuntimeException("Erro ao salvar no banco: " + e.getMessage());
    }
}
    /**
     * Retorna a lista de todos os planos cadastrados.
     */
    public List<Plano> listarTodos() {
        String sql = "SELECT * FROM planos";
        List<Plano> lista = new ArrayList<>();
        
        try (Connection conn = ConnectionFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Plano p = new Plano();
                p.setId(rs.getLong("id")); // ESSA LINHA É FUNDAMENTAL
                p.setDescricao(rs.getString("descricao"));
                p.setValor(rs.getDouble("valor"));
                p.setDuracaoMeses(rs.getInt("duracao_meses"));
                lista.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar planos do banco: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Remove um plano do banco de dados pelo ID.
     */
    public void excluir(Long id) {
        String sql = "DELETE FROM planos WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir plano: " + e.getMessage());
        }
    }
}