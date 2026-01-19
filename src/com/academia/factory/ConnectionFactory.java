package com.academia.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável por estabelecer a conexão com o banco de dados MySQL.
 */
public class ConnectionFactory {

    // Endereço do banco: sysacademia é o nome do Schema no MySQL Workbench
    private static final String URL = "jdbc:mysql://localhost:3306/sysacademia?useTimezone=true&serverTimezone=UTC";
    private static final String USUARIO = "root"; // Usuário padrão do MySQL
    private static final String SENHA = "Digo2211!"; // A senha que você definiu na instalação

    /**
     * Retorna uma conexão ativa com o banco de dados.
     */
    public static Connection getConexao() throws SQLException {
        try {
            // Opcional no Java moderno, mas garante o carregamento do Driver
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver do MySQL não encontrado!", e);
        }
    }
}