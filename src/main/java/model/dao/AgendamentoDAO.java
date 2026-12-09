package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Agendamento;
import model.bean.Procedimento;

/** DAO do Agendamento: conversa com as tabelas agendamento e agendamento_procedimento (relação N:N). */
public class AgendamentoDAO {

    // CREATE: insere um novo registro no banco de dados
    public void create(Agendamento a) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;

        try {
            // Salva o agendamento e o seus procedimentos juntos (ou salva tudo, ou nada)
            con.setAutoCommit(false);

            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "INSERT INTO agendamento(data_hora, status, cliente_id_cliente, "
                    + "profissional_id_profissional) VALUES(?,?,?,?)";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setTimestamp(1, a.getDataHora());
            stmt.setString(2, a.getStatus());
            stmt.setInt(3, a.getCliente().getId());           // Associação com Cliente
            stmt.setInt(4, a.getProfissional().getId());      // Associação com Profissional
            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            // Pega o id gerado para o agendamento
            rs = stmt.getGeneratedKeys();
            // Se encontrou uma linha, monta o objeto com os dados dela
            if(rs.next()) {
                a.setId(rs.getInt(1));
            }

            // Associação muitos para muitos: um registro para cada procedimento
            inserirProcedimentos(con, a);

            // Confirma (grava de vez) todas as operações da transação
            con.commit();

            JOptionPane.showMessageDialog(null, "Agendamento cadastrado com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            desfazer(con);
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Agendamento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
    }

    // READ (lista): busca todos os registros da tabela
    public ArrayList<Agendamento> read() {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;
        // Lista que vai guardar os objetos encontrados
        ArrayList<Agendamento> lista = new ArrayList<>();

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM agendamento ORDER BY data_hora DESC";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Percorre cada linha do resultado, criando um objeto para cada uma
            while(rs.next()) {
                lista.add(montarAgendamento(rs));
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Agendamentos. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return lista;
    }

    // READ (por id): busca um único registro pelo seu id
    public Agendamento read(int id) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;
        // rs guarda o resultado de uma consulta (SELECT)
        ResultSet rs = null;

        try {
            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "SELECT * FROM agendamento WHERE id_agendamento = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, id);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            // Se encontrou uma linha, monta o objeto com os dados dela
            if(rs.next()) {
                return montarAgendamento(rs);
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Agendamento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    // UPDATE: altera os dados de um registro que já existe
    public void update(Agendamento a) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Inicia uma transação: só grava no banco se todas as operações derem certo
            con.setAutoCommit(false);

            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "UPDATE agendamento "
                    + "SET data_hora = ?, status = ?, cliente_id_cliente = ?, "
                    + "profissional_id_profissional = ? "
                    + "WHERE id_agendamento = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setTimestamp(1, a.getDataHora());
            stmt.setString(2, a.getStatus());
            stmt.setInt(3, a.getCliente().getId());
            stmt.setInt(4, a.getProfissional().getId());
            stmt.setInt(5, a.getId());
            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            // Apaga os procedimentos antigos e grava os novos
            apagarProcedimentos(con, a.getId());
            inserirProcedimentos(con, a);

            // Confirma (grava de vez) todas as operações da transação
            con.commit();

            JOptionPane.showMessageDialog(null, "Agendamento atualizado com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            desfazer(con);
            JOptionPane.showMessageDialog(null, "Falha ao editar Agendamento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // DESTROY: exclui um registro do banco
    public void destroy(Agendamento a) {
        // Abre a conexão com o banco de dados
        Connection con = Conexao.getConexao();
        // stmt guarda o comando SQL que será executado
        PreparedStatement stmt = null;

        try {
            // Inicia uma transação: só grava no banco se todas as operações derem certo
            con.setAutoCommit(false);

            // Primeiro apaga a tabela de relação (muitos para muitos), depois o agendamento
            apagarProcedimentos(con, a.getId());

            // Comando SQL (cada ? será trocado por um valor, na ordem)
            String query = "DELETE FROM agendamento WHERE id_agendamento = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, a.getId());
            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();

            // Confirma (grava de vez) todas as operações da transação
            con.commit();

            JOptionPane.showMessageDialog(null, "Agendamento excluído com sucesso!");
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            desfazer(con);
            JOptionPane.showMessageDialog(null, "Falha ao excluir Agendamento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // ---------- Métodos auxiliares ----------

    // Cria um Agendamento a partir da linha atual do ResultSet (com as associações)
    private Agendamento montarAgendamento(ResultSet rs) throws SQLException {
        Agendamento a = new Agendamento();
        a.setId(rs.getInt("id_agendamento"));
        a.setDataHora(rs.getTimestamp("data_hora"));
        a.setStatus(rs.getString("status"));

        // Definir os atributos das associações (fk)
        a.setCliente(new ClienteDAO().read(rs.getInt("cliente_id_cliente")));
        a.setProfissional(new ProfissionalDAO().read(rs.getInt("profissional_id_profissional")));

        // Associação muitos para muitos
        a.setProcedimentos(lerProcedimentos(a.getId()));

        return a;
    }

    // Busca os procedimentos de um agendamento na tabela agendamento_procedimento
    private ArrayList<Procedimento> lerProcedimentos(int idAgendamento) {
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
            String query = "SELECT id_procedimento FROM agendamento_procedimento WHERE id_agendamento = ?";
            // Prepara o comando SQL para ser executado
            stmt = con.prepareStatement(query);
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, idAgendamento);
            // Executa a consulta (SELECT) e guarda o resultado em rs
            rs = stmt.executeQuery();

            ProcedimentoDAO daoProcedimento = new ProcedimentoDAO();
            // Percorre cada linha do resultado, criando um objeto para cada uma
            while(rs.next()) {
                lista.add(daoProcedimento.read(rs.getInt("id_procedimento")));
            }
        }
        // Se der erro no banco, avisa o usuário
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Procedimentos do Agendamento. Erro: " + ex.getMessage());
        }
        // Sempre fecha a conexão, tendo dado certo ou não
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return lista;
    }

    // Auxiliar: grava um registro em agendamento_procedimento para cada procedimento
    private void inserirProcedimentos(Connection con, Agendamento a) throws SQLException {
        // Comando SQL (cada ? será trocado por um valor, na ordem)
        String query = "INSERT INTO agendamento_procedimento(id_agendamento, id_procedimento) VALUES(?,?)";

        try (PreparedStatement stmt = con.prepareStatement(query)) {
            for(Procedimento p : a.getProcedimentos()) {
                // Troca cada ? da consulta pelo valor correspondente
                stmt.setInt(1, a.getId());
                stmt.setInt(2, p.getId());
                // Executa o comando (INSERT/UPDATE/DELETE) no banco
                stmt.executeUpdate();
            }
        }
    }

    // Auxiliar: apaga os procedimentos de um agendamento na tabela de relação
    private void apagarProcedimentos(Connection con, int idAgendamento) throws SQLException {
        // Comando SQL (cada ? será trocado por um valor, na ordem)
        String query = "DELETE FROM agendamento_procedimento WHERE id_agendamento = ?";

        try (PreparedStatement stmt = con.prepareStatement(query)) {
            // Troca cada ? da consulta pelo valor correspondente
            stmt.setInt(1, idAgendamento);
            // Executa o comando (INSERT/UPDATE/DELETE) no banco
            stmt.executeUpdate();
        }
    }

    // Auxiliar: desfaz a transação em caso de erro
    private void desfazer(Connection con) {
        try {
            // Desfaz tudo o que a transação tinha feito
            con.rollback();
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao desfazer a operação. Erro: " + ex.getMessage());
        }
    }
}
