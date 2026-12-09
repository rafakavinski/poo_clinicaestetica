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
import model.bean.Profissional;
import model.dao.ProfissionalDAO;

/** Tela de gerenciamento de Profissionais (CRUD completo). */
public class TelaProfissional extends JInternalFrame {

    // Objeto selecionado na tabela (usado nos botões Editar e Excluir)
    private Profissional meuProfissional;

    // Campos de texto do formulário
    private JTextField txtNome;
    private JTextField txtEspecialidade;
    private JTextField txtTelefone;
    // Botões da tela
    private JButton btnSalvar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    // Tabela que mostra os registros cadastrados
    private JTable tblCadastrados;

    // Construtor: monta a tela e carrega os dados do banco ao abrir
    public TelaProfissional() {
        initComponents();
        preencherTabela();
        limpar();
    }

    // Limpa o formulário e volta a tela ao estado inicial (só Salvar Novo ativo)
    public void limpar() {
        txtNome.setText("");
        txtEspecialidade.setText("");
        txtTelefone.setText("");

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
        ProfissionalDAO dao = new ProfissionalDAO();

        for(Profissional p : dao.read()) {
            dtm.addRow(new Object[] {
                p.getId(),
                p.getNome(),
                p.getEspecialidade(),
                p.getTelefone()
            });
        }
    }

    // Monta a tela: cria os componentes, organiza o layout e liga os botões às ações
    private void initComponents() {
        setTitle("Gerenciar Profissionais");
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        txtNome = new JTextField(25);
        txtEspecialidade = new JTextField(25);
        txtTelefone = new JTextField(15);
        btnSalvar = new JButton("Salvar Novo");
        btnEditar = new JButton("Editar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");

        tblCadastrados = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] {"ID", "Nome", "Especialidade", "Telefone"}) {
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
        adicionar(form, g, "Especialidade:", txtEspecialidade, 1);
        adicionar(form, g, "Telefone:", txtTelefone, 2);

        JPanel botoes = new JPanel();
        botoes.add(btnSalvar);
        botoes.add(btnEditar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);
        g.gridx = 1; g.gridy = 3;
        form.add(botoes, g);

        btnSalvar.addActionListener(evt -> btnSalvarActionPerformed());
        btnEditar.addActionListener(evt -> btnEditarActionPerformed());
        btnExcluir.addActionListener(evt -> btnExcluirActionPerformed());
        btnLimpar.addActionListener(evt -> limpar());

        setLayout(new BorderLayout());
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tblCadastrados), BorderLayout.CENTER);

        setSize(620, 460);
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
        Profissional meuProfissional = new Profissional();
        meuProfissional.setNome(txtNome.getText());
        meuProfissional.setEspecialidade(txtEspecialidade.getText());
        meuProfissional.setTelefone(txtTelefone.getText());

        ProfissionalDAO dao = new ProfissionalDAO();
        dao.create(meuProfissional);

        limpar();
        preencherTabela();
    }

    // Ao clicar numa linha da tabela: busca o registro (read por id) e preenche o formulário
    private void tblCadastradosMouseClicked() {
        int linha = tblCadastrados.getSelectedRow();

        if(linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();

            ProfissionalDAO dao = new ProfissionalDAO();
            meuProfissional = dao.read(Integer.parseInt(id));

            txtNome.setText(meuProfissional.getNome());
            txtEspecialidade.setText(meuProfissional.getEspecialidade());
            txtTelefone.setText(meuProfissional.getTelefone());

            btnSalvar.setEnabled(false);
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
        }
    }

    // Botão Editar: atualiza o objeto selecionado e chama o update do DAO
    private void btnEditarActionPerformed() {
        meuProfissional.setNome(txtNome.getText());
        meuProfissional.setEspecialidade(txtEspecialidade.getText());
        meuProfissional.setTelefone(txtTelefone.getText());

        ProfissionalDAO dao = new ProfissionalDAO();
        dao.update(meuProfissional);

        limpar();
        preencherTabela();
    }

    // Botão Excluir: pede confirmação e chama o destroy do DAO
    private void btnExcluirActionPerformed() {
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este Profissional?");

        if(opcao == JOptionPane.YES_OPTION) {
            ProfissionalDAO dao = new ProfissionalDAO();
            dao.destroy(meuProfissional);

            limpar();
            preencherTabela();
        }
    }
}
