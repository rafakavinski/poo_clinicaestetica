package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Profissional;

/** DAO do Profissional: classe que conversa com a tabela profissional no banco (CRUD). */
public class ProfissionalDAO {

    // CREATE: insere um novo registro no banco de dados
    public void create(Profissional p) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "INSERT INTO profissional(nome, especialidade, telefone) VALUES(?,?,?)";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getEspecialidade());
            stmt.setString(3, p.getTelefone());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Profissional cadastrado com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Profissional. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // READ (lista): busca todos os registros da tabela
    public ArrayList<Profissional> read() {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;
        // Lista que vai guardar os objetos encontrados
        ArrayList<Profissional> lista = new ArrayList<>();

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM profissional";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Percorre cada linha do resultado, criando um objeto para cada uma
            while(rs.next()) {
                Profissional p = new Profissional();
                p.setId(rs.getInt("id_profissional"));
                p.setNome(rs.getString("nome"));
                p.setEspecialidade(rs.getString("especialidade"));
                p.setTelefone(rs.getString("telefone"));

                lista.add(p);
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Profissionais. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return lista;
    }

    // READ (por id): busca um único registro pelo seu id
    public Profissional read(int id) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM profissional WHERE id_profissional = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, id);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Se encontrou uma linha, monta o objeto com os dados dela
            if(rs.next()) {
                Profissional p = new Profissional();
                p.setId(rs.getInt("id_profissional"));
                p.setNome(rs.getString("nome"));
                p.setEspecialidade(rs.getString("especialidade"));
                p.setTelefone(rs.getString("telefone"));

                return p;
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Profissional. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    // UPDATE: altera os dados de um registro que já existe
    public void update(Profissional p) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "UPDATE profissional "
                    + "SET nome = ?, especialidade = ?, telefone = ? "
                    + "WHERE id_profissional = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getEspecialidade());
            stmt.setString(3, p.getTelefone());
            stmt.setInt(4, p.getId());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Profissional atualizado com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Profissional. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // DESTROY: exclui um registro do banco
    public void destroy(Profissional p) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "DELETE FROM profissional WHERE id_profissional = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, p.getId());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Profissional excluído com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Profissional. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
