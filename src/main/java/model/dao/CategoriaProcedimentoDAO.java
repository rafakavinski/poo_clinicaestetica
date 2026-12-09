package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.CategoriaProcedimento;

/** DAO da Categoria: classe que conversa com a tabela categoria_procedimento no banco (CRUD). */
public class CategoriaProcedimentoDAO {

    // CREATE: insere um novo registro no banco de dados
    public void create(CategoriaProcedimento c) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "INSERT INTO categoria_procedimento(nome) VALUES(?)";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setString(1, c.getNome());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Categoria cadastrada com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Categoria. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // UPDATE: altera os dados de um registro que já existe
    public void update(CategoriaProcedimento c) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "UPDATE categoria_procedimento SET nome = ? WHERE id_categoria = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setString(1, c.getNome());
            stmt.setInt(2, c.getId());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Categoria atualizada com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Categoria. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // DESTROY: exclui um registro do banco
    public void destroy(CategoriaProcedimento c) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "DELETE FROM categoria_procedimento WHERE id_categoria = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, c.getId());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Categoria excluída com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Categoria. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // READ (lista): busca todos os registros da tabela
    public ArrayList<CategoriaProcedimento> read() {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;
        // Lista que vai guardar os objetos encontrados
        ArrayList<CategoriaProcedimento> lista = new ArrayList<>();

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM categoria_procedimento";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Percorre cada linha do resultado, criando um objeto para cada uma
            while(rs.next()) {
                CategoriaProcedimento c = new CategoriaProcedimento();
                c.setId(rs.getInt("id_categoria"));
                c.setNome(rs.getString("nome"));

                lista.add(c);
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Categorias. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return lista;
    }

    // READ (por id): busca um único registro pelo seu id
    public CategoriaProcedimento read(int id) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM categoria_procedimento WHERE id_categoria = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, id);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Se encontrou uma linha, monta o objeto com os dados dela
            if(rs.next()) {
                CategoriaProcedimento c = new CategoriaProcedimento();
                c.setId(rs.getInt("id_categoria"));
                c.setNome(rs.getString("nome"));

                return c;
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Categoria. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }
}
