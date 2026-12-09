package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Classe que abre e fecha a conexão com o banco MySQL (JDBC). */
public class Conexao {
    //private static final String URL = "jdbc:SGBD://SERVIDOR:PORTA/NOME_DA_BASE";
    private static final String URL = "jdbc:mysql://localhost:3306/bd_clinicaestetica";
    private static final String USUARIO = "root";   // <-- ajuste para o seu usuário do MySQL
    private static final String SENHA = "root";     // <-- ajuste para a sua senha

    // Abre e devolve a conexão com o banco; as outras classes (DAOs) usam este método
    public static Connection getConexao() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
            throw new RuntimeException("erro na conexão com o BD");
        }
    }

    // Fecha a conexão (versão 1: só a conexão)
    public static void fecharConexao(Connection con) {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Fecha a conexão e o comando SQL
    public static void fecharConexao(Connection con, PreparedStatement stmt) {
        fecharConexao(con);

        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Fecha a conexão, o comando SQL e o resultado da consulta
    public static void fecharConexao(Connection con, PreparedStatement stmt, ResultSet rs) {
        fecharConexao(con, stmt);

        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
