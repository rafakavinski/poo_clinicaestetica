package views;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.bean.Cliente;
import model.dao.ClienteDAO;

/** Tela de gerenciamento de Clientes (CRUD completo). */
public class TelaCliente extends JInternalFrame {

    // Objeto selecionado na tabela (usado nos botões Editar e Excluir)
    private Cliente meuCliente;

    // Campos de texto do formulário
    private JTextField txtNome;
    private JTextField txtEmail;
    private JTextField txtTelefone;
    private JTextField txtCpf;
    // Botões da tela
    private JButton btnSalvar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    // Tabela que mostra os registros cadastrados
    private JTable tblCadastrados;

    // Construtor: monta a tela e carrega os dados do banco ao abrir
    public TelaCliente() {
        initComponents();
        preencherTabela();
        limpar();
    }

    // Método para limpar a tela
    public void limpar() {
        txtNome.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
        txtCpf.setText("");

        tblCadastrados.clearSelection();

        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
        txtNome.requestFocus();
    }

    // Busca os registros no banco (via DAO) e mostra na tabela
    public void preencherTabela() {
        DefaultTableModel dtm = (DefaultTableModel) tblCadastrados.getModel();
        dtm.setRowCount(0);
        ClienteDAO dao = new ClienteDAO();

        for(Cliente c : dao.read()) {
            dtm.addRow(new Object[] {
                c.getId(),
                c.getNome(),
                c.getEmail(),
                c.getTelefone(),
                c.getCpf()
            });
        }
    }

    // Monta a tela: cria os componentes, organiza o layout e liga os botões às ações
    private void initComponents() {
        setTitle("Gerenciar Clientes");
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        txtNome = new JTextField(25);
        txtEmail = new JTextField(25);
        txtTelefone = new JTextField(15);
        txtCpf = new JTextField(14);
        btnSalvar = new JButton("Salvar Novo");
        btnEditar = new JButton("Editar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");

        tblCadastrados = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] {"ID", "Nome", "E-mail", "Telefone", "CPF"}) {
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

        adicionar(form, g, "Nome:", txtNome, 0);
        adicionar(form, g, "E-mail:", txtEmail, 1);
        adicionar(form, g, "Telefone:", txtTelefone, 2);
        adicionar(form, g, "CPF:", txtCpf, 3);

        JPanel botoes = new JPanel();
        botoes.add(btnSalvar);
        botoes.add(btnEditar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);
        g.gridx = 1; g.gridy = 4;
        form.add(botoes, g);

        btnSalvar.addActionListener(evt -> btnSalvarActionPerformed());
        btnEditar.addActionListener(evt -> btnEditarActionPerformed());
        btnExcluir.addActionListener(evt -> btnExcluirActionPerformed());
        btnLimpar.addActionListener(evt -> limpar());

        setLayout(new BorderLayout());
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tblCadastrados), BorderLayout.CENTER);

        setSize(620, 480);
    }

    // Auxiliar: coloca um rótulo e um campo lado a lado no formulário
    private void adicionar(JPanel painel, GridBagConstraints g, String rotulo, JTextField campo, int linha) {
        g.gridx = 0; g.gridy = linha;
        painel.add(new JLabel(rotulo), g);
        g.gridx = 1;
        painel.add(campo, g);
    }

    // Botão Salvar Novo: lê o formulário e chama o create do DAO
    private void btnSalvarActionPerformed() {
        // Instanciar um objeto de Cliente (model.bean)
        Cliente meuCliente = new Cliente();

        // Definir os valores dos atributos a partir do formulário
        meuCliente.setNome(txtNome.getText());
        meuCliente.setEmail(txtEmail.getText());
        meuCliente.setTelefone(txtTelefone.getText());
        meuCliente.setCpf(txtCpf.getText());

        // Instanciar um objeto da classe ClienteDAO
        ClienteDAO dao = new ClienteDAO();
        dao.create(meuCliente);

        limpar();
        preencherTabela();
    }

    // Ao clicar numa linha da tabela: busca o registro (read por id) e preenche o formulário
    private void tblCadastradosMouseClicked() {
        int linha = tblCadastrados.getSelectedRow();

        // Se alguma linha estiver selecionada
        if(linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();

            ClienteDAO dao = new ClienteDAO();
            meuCliente = dao.read(Integer.parseInt(id));

            // Preencher os campos do formulário
            txtNome.setText(meuCliente.getNome());
            txtEmail.setText(meuCliente.getEmail());
            txtTelefone.setText(meuCliente.getTelefone());
            txtCpf.setText(meuCliente.getCpf());

            btnSalvar.setEnabled(false);
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
        }
    }

    // Botão Editar: atualiza o objeto selecionado e chama o update do DAO
    private void btnEditarActionPerformed() {
        // Atualizar as informações do objeto meuCliente
        meuCliente.setNome(txtNome.getText());
        meuCliente.setEmail(txtEmail.getText());
        meuCliente.setTelefone(txtTelefone.getText());
        meuCliente.setCpf(txtCpf.getText());

        ClienteDAO dao = new ClienteDAO();
        dao.update(meuCliente);

        limpar();
        preencherTabela();
    }

    // Botão Excluir: pede confirmação e chama o destroy do DAO
    private void btnExcluirActionPerformed() {
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este Cliente?");

        if(opcao == JOptionPane.YES_OPTION) {
            ClienteDAO dao = new ClienteDAO();
            dao.destroy(meuCliente);

            limpar();
            preencherTabela();
        }
    }
}
