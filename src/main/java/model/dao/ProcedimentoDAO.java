package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.CategoriaProcedimento;
import model.bean.Procedimento;

/** DAO do Procedimento: classe que conversa com a tabela procedimento no banco (CRUD). A FK da categoria vira um objeto. */
public class ProcedimentoDAO {

    // CREATE: insere um novo registro no banco de dados
    public void create(Procedimento p) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "INSERT INTO procedimento(nome, descricao, duracao_minutos, preco, "
                    + "categoria_procedimento_id_categoria) VALUES(?,?,?,?,?)";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getDescricao());
            stmt.setInt(3, p.getDuracaoMinutos());
            stmt.setDouble(4, p.getPreco());
            stmt.setInt(5, p.getCategoria().getId()); // Associação com a classe CategoriaProcedimento

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Procedimento cadastrado com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Procedimento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // READ (lista): busca todos os registros da tabela
    public ArrayList<Procedimento> read() {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;
        // Lista que vai guardar os objetos encontrados
        ArrayList<Procedimento> lista = new ArrayList<>();

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM procedimento";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Percorre cada linha do resultado, criando um objeto para cada uma
            while(rs.next()) {
                Procedimento p = new Procedimento();
                p.setId(rs.getInt("id_procedimento"));
                p.setNome(rs.getString("nome"));
                p.setDescricao(rs.getString("descricao"));
                p.setDuracaoMinutos(rs.getInt("duracao_minutos"));
                p.setPreco(rs.getDouble("preco"));

                // Definir o atributo da associação (fk)
                CategoriaProcedimentoDAO daoCategoria = new CategoriaProcedimentoDAO();
                CategoriaProcedimento c = daoCategoria.read(rs.getInt("categoria_procedimento_id_categoria"));
                p.setCategoria(c);

                lista.add(p);
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Procedimentos. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return lista;
    }

    // READ (por id): busca um único registro pelo seu id
    public Procedimento read(int id) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM procedimento WHERE id_procedimento = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, id);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Se encontrou uma linha, monta o objeto com os dados dela
            if(rs.next()) {
                Procedimento p = new Procedimento();
                p.setId(rs.getInt("id_procedimento"));
                p.setNome(rs.getString("nome"));
                p.setDescricao(rs.getString("descricao"));
                p.setDuracaoMinutos(rs.getInt("duracao_minutos"));
                p.setPreco(rs.getDouble("preco"));

                // Definir o atributo da associação (fk)
                CategoriaProcedimentoDAO daoCategoria = new CategoriaProcedimentoDAO();
                CategoriaProcedimento c = daoCategoria.read(rs.getInt("categoria_procedimento_id_categoria"));
                p.setCategoria(c);

                return p;
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Procedimento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    // UPDATE: altera os dados de um registro que já existe
    public void update(Procedimento p) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "UPDATE procedimento "
                    + "SET nome = ?, descricao = ?, duracao_minutos = ?, preco = ?, "
                    + "categoria_procedimento_id_categoria = ? "
                    + "WHERE id_procedimento = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getDescricao());
            stmt.setInt(3, p.getDuracaoMinutos());
            stmt.setDouble(4, p.getPreco());
            stmt.setInt(5, p.getCategoria().getId());
            stmt.setInt(6, p.getId());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Procedimento atualizado com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Procedimento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // DESTROY: exclui um registro do banco
    public void destroy(Procedimento p) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "DELETE FROM procedimento WHERE id_procedimento = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, p.getId());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Procedimento excluído com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Procedimento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
