package views;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.bean.Agendamento;
import model.bean.Cliente;
import model.bean.Procedimento;
import model.bean.Profissional;
import model.dao.AgendamentoDAO;
import model.dao.ClienteDAO;
import model.dao.ProcedimentoDAO;
import model.dao.ProfissionalDAO;

/** Tela de gerenciamento de Agendamentos (FKs de Cliente e Profissional + lista de Procedimentos). */
public class TelaAgendamento extends JInternalFrame {

    // Converte data/hora entre texto (formulário) e objeto, como no exemplo do professor
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    // Objeto selecionado na tabela (usado nos botões Editar e Excluir)
    private Agendamento meuAgendamento;

    // Campos de texto do formulário
    private JTextField txtDataHora;
    // Caixa de seleção (combo): o usuário escolhe um item, que vira a chave estrangeira
    private JComboBox<String> cmbStatus;
    private JComboBox<Cliente> cmbCliente;
    private JComboBox<Profissional> cmbProfissional;
    // Lista com seleção múltipla (relação muitos para muitos)
    private JList<Procedimento> lstProcedimentos;
    // Modelo que guarda os itens da lista
    private DefaultListModel<Procedimento> modeloProcedimentos;
    // Botões da tela
    private JButton btnSalvar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    // Tabela que mostra os registros cadastrados
    private JTable tblCadastrados;

    // Construtor: monta a tela e carrega os dados do banco ao abrir
    public TelaAgendamento() {
        initComponents();

        preencherTabela();
        preencherComboCliente();
        preencherComboProfissional();
        preencherListaProcedimentos();
        limpar();
    }

    // Limpa o formulário e volta a tela ao estado inicial (só Salvar Novo ativo)
    public void limpar() {
        txtDataHora.setText("");
        cmbStatus.setSelectedIndex(0);
        if(cmbCliente.getItemCount() > 0) {
            cmbCliente.setSelectedIndex(0);
        }
        if(cmbProfissional.getItemCount() > 0) {
            cmbProfissional.setSelectedIndex(0);
        }
        lstProcedimentos.clearSelection();

        tblCadastrados.clearSelection();

        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
        txtDataHora.requestFocus();
    }

    // Busca os registros no banco (via DAO) e mostra na tabela
    public void preencherTabela() {
        DefaultTableModel dtm = (DefaultTableModel) tblCadastrados.getModel();
        AgendamentoDAO dao = new AgendamentoDAO();

        dtm.setRowCount(0);

        for(Agendamento a : dao.read()) {
            // Junta os nomes dos procedimentos em um único texto
            StringBuilder nomes = new StringBuilder();
            for(Procedimento p : a.getProcedimentos()) {
                if(nomes.length() > 0) {
                    nomes.append(", ");
                }
                nomes.append(p.getNome());
            }

            dtm.addRow(new Object[] {
                a.getId(),
                sdf.format(a.getDataHora()),
                a.getCliente(),
                a.getProfissional(),
                a.getStatus(),
                nomes.toString()
            });
        }
    }

    // Método para preencher o combobox de Cliente
    public void preencherComboCliente() {
        ClienteDAO dao = new ClienteDAO();

        for(Cliente c : dao.read()) {
            cmbCliente.addItem(c);
        }
    }

    // Método para preencher o combobox de Profissional
    public void preencherComboProfissional() {
        ProfissionalDAO dao = new ProfissionalDAO();

        for(Profissional p : dao.read()) {
            cmbProfissional.addItem(p);
        }
    }

    // Método para preencher a lista de Procedimentos (seleção múltipla)
    public void preencherListaProcedimentos() {
        ProcedimentoDAO dao = new ProcedimentoDAO();

        for(Procedimento p : dao.read()) {
            modeloProcedimentos.addElement(p);
        }
    }

    // Monta a tela: cria os componentes, organiza o layout e liga os botões às ações
    private void initComponents() {
        setTitle("Gerenciar Agendamentos");
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        txtDataHora = new JTextField(16);
        cmbStatus = new JComboBox<>(new String[] {"Agendado", "Realizado", "Cancelado"});
        cmbCliente = new JComboBox<>();
        cmbProfissional = new JComboBox<>();
        modeloProcedimentos = new DefaultListModel<>();
        lstProcedimentos = new JList<>(modeloProcedimentos);
        lstProcedimentos.setVisibleRowCount(4);
        btnSalvar = new JButton("Salvar Novo");
        btnEditar = new JButton("Editar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");

        tblCadastrados = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] {"ID", "Data/Hora", "Cliente", "Profissional", "Status", "Procedimentos"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        tblCadastrados.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCadastradosMouseClicked();
            }
        });

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.anchor = GridBagConstraints.WEST;

        adicionar(form, g, "Data/Hora (dd/mm/aaaa hh:mm):", txtDataHora, 0);
        adicionar(form, g, "Status:", cmbStatus, 1);
        adicionar(form, g, "Cliente:", cmbCliente, 2);
        adicionar(form, g, "Profissional:", cmbProfissional, 3);
        adicionar(form, g, "Procedimentos (Ctrl para vários):", new JScrollPane(lstProcedimentos), 4);

        JPanel botoes = new JPanel();
        botoes.add(btnSalvar);
        botoes.add(btnEditar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);
        g.gridx = 1; g.gridy = 5;
        form.add(botoes, g);

        btnSalvar.addActionListener(evt -> btnSalvarActionPerformed());
        btnEditar.addActionListener(evt -> btnEditarActionPerformed());
        btnExcluir.addActionListener(evt -> btnExcluirActionPerformed());
        btnLimpar.addActionListener(evt -> limpar());

        setLayout(new BorderLayout());
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tblCadastrados), BorderLayout.CENTER);

        setSize(760, 600);
    }

    // Auxiliar: coloca um rótulo e um campo lado a lado no formulário
    private void adicionar(JPanel painel, GridBagConstraints g, String rotulo,
            java.awt.Component campo, int linha) {
        g.gridx = 0; g.gridy = linha;
        painel.add(new JLabel(rotulo), g);
        g.gridx = 1;
        painel.add(campo, g);
    }

    // Lê os campos do formulário para dentro do objeto; retorna false se algo estiver inválido
    private boolean preencherObjeto(Agendamento a) {
        // Conversão da data a partir do formulário: texto -> java.util.Date -> Timestamp
        sdf.setLenient(false); // não aceita datas impossíveis (ex.: 32/13/2026)
        try {
            java.util.Date dataAnalisada = sdf.parse(txtDataHora.getText().trim());
            a.setDataHora(new java.sql.Timestamp(dataAnalisada.getTime()));
        } catch(ParseException ex) {
            JOptionPane.showMessageDialog(this, "Falha ao converter a data informada. Use o formato dd/mm/aaaa hh:mm (ex.: 20/12/2026 14:30).");
            return false;
        }

        a.setStatus((String) cmbStatus.getSelectedItem());

        // Para as associações com Cliente e Profissional
        Cliente cliente = (Cliente) cmbCliente.getSelectedItem();
        Profissional profissional = (Profissional) cmbProfissional.getSelectedItem();
        if(cliente == null || profissional == null) {
            JOptionPane.showMessageDialog(this, "Cadastre ao menos um Cliente e um Profissional.");
            return false;
        }
        a.setCliente(cliente);
        a.setProfissional(profissional);

        // Para a associação muitos para muitos com Procedimento
        ArrayList<Procedimento> escolhidos = new ArrayList<>(lstProcedimentos.getSelectedValuesList());
        if(escolhidos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione ao menos um Procedimento.");
            return false;
        }
        a.setProcedimentos(escolhidos);

        return true;
    }

    // Botão Salvar Novo: lê o formulário e chama o create do DAO
    private void btnSalvarActionPerformed() {
        meuAgendamento = new Agendamento();

        if(preencherObjeto(meuAgendamento)) {
            AgendamentoDAO dao = new AgendamentoDAO();
            dao.create(meuAgendamento);

            limpar();
            preencherTabela();
        }
    }

    // Ao clicar numa linha da tabela: busca o registro (read por id) e preenche o formulário
    private void tblCadastradosMouseClicked() {
        int linha = tblCadastrados.getSelectedRow();

        if(linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();
            AgendamentoDAO dao = new AgendamentoDAO();

            meuAgendamento = dao.read(Integer.parseInt(id));

            // Conversão inversa (da tabela para o formulário): objeto Timestamp -> texto
            txtDataHora.setText(sdf.format(meuAgendamento.getDataHora()));
            cmbStatus.setSelectedItem(meuAgendamento.getStatus());
            // Para pré-selecionar Cliente e Profissional
            cmbCliente.setSelectedItem(meuAgendamento.getCliente());
            cmbProfissional.setSelectedItem(meuAgendamento.getProfissional());

            // Para pré-selecionar os Procedimentos na lista
            lstProcedimentos.clearSelection();
            for(int i = 0; i < modeloProcedimentos.size(); i++) {
                if(meuAgendamento.getProcedimentos().contains(modeloProcedimentos.get(i))) {
                    lstProcedimentos.addSelectionInterval(i, i);
                }
            }

            btnSalvar.setEnabled(false);
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
        }
    }

    // Botão Editar: atualiza o objeto selecionado e chama o update do DAO
    private void btnEditarActionPerformed() {
        if(preencherObjeto(meuAgendamento)) {
            AgendamentoDAO dao = new AgendamentoDAO();
            dao.update(meuAgendamento);

            limpar();
            preencherTabela();
        }
    }

    // Botão Excluir: pede confirmação e chama o destroy do DAO
    private void btnExcluirActionPerformed() {
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este Agendamento?");

        if(opcao == JOptionPane.YES_OPTION) {
            AgendamentoDAO dao = new AgendamentoDAO();
            dao.destroy(meuAgendamento);

            limpar();
            preencherTabela();
        }
    }
}
