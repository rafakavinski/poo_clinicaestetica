package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Cliente;

/** DAO do Cliente: classe que conversa com a tabela cliente no banco (CRUD). */
public class ClienteDAO {

    // CREATE: insere um novo registro no banco de dados
    public void create(Cliente c) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "INSERT INTO cliente(nome, email, telefone, cpf) VALUES(?,?,?,?)";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getEmail());
            stmt.setString(3, c.getTelefone());
            stmt.setString(4, c.getCpf());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Cliente. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // READ (lista): busca todos os registros da tabela
    public ArrayList<Cliente> read() {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;
        // Lista que vai guardar os objetos encontrados
        ArrayList<Cliente> listaClientes = new ArrayList<>();

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM cliente";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);

            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Percorre cada linha do resultado, criando um objeto para cada uma
            while(rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id_cliente"));
                c.setNome(rs.getString("nome"));
                c.setEmail(rs.getString("email"));
                c.setTelefone(rs.getString("telefone"));
                c.setCpf(rs.getString("cpf"));

                listaClientes.add(c);
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Clientes. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return listaClientes;
    }

    // READ (por id): busca um único registro pelo seu id
    public Cliente read(int id) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM cliente WHERE id_cliente = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, id);

            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Se encontrou uma linha, monta o objeto com os dados dela
            if(rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id_cliente"));
                c.setNome(rs.getString("nome"));
                c.setEmail(rs.getString("email"));
                c.setTelefone(rs.getString("telefone"));
                c.setCpf(rs.getString("cpf"));

                return c;
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Cliente. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    // UPDATE: altera os dados de um registro que já existe
    public void update(Cliente c) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "UPDATE cliente "
                    + "SET nome = ?, email = ?, telefone = ?, cpf = ? "
                    + "WHERE id_cliente = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getEmail());
            stmt.setString(3, c.getTelefone());
            stmt.setString(4, c.getCpf());
            stmt.setInt(5, c.getId());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Cliente atualizado com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Cliente. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // DESTROY: exclui um registro do banco
    public void destroy(Cliente c) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "DELETE FROM cliente WHERE id_cliente = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, c.getId());

            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Cliente excluído com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Cliente. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
