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
import model.bean.CategoriaProcedimento;
import model.dao.CategoriaProcedimentoDAO;

/** Tela de gerenciamento de Categorias de Procedimento (CRUD completo). */
public class TelaCategoria extends JInternalFrame {

    // Objeto selecionado na tabela (usado nos botões Editar e Excluir)
    private CategoriaProcedimento minhaCategoria;

    // Campos de texto do formulário
    private JTextField txtNome;
    // Botões da tela
    private JButton btnSalvar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    // Tabela que mostra os registros cadastrados
    private JTable tblCadastrados;

    // Construtor: monta a tela e carrega os dados do banco ao abrir
    public TelaCategoria() {
        initComponents();
        preencherTabela();
        limpar();
    }

    // Limpa o formulário e volta a tela ao estado inicial (só Salvar Novo ativo)
    public void limpar() {
        txtNome.setText("");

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
        CategoriaProcedimentoDAO dao = new CategoriaProcedimentoDAO();

        for(CategoriaProcedimento c : dao.read()) {
            dtm.addRow(new Object[] {
                c.getId(),
                c.getNome()
            });
        }
    }

    // Monta a tela: cria os componentes, organiza o layout e liga os botões às ações
    private void initComponents() {
        setTitle("Gerenciar Categorias de Procedimento");
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        txtNome = new JTextField(25);
        btnSalvar = new JButton("Salvar Novo");
        btnEditar = new JButton("Editar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");

        tblCadastrados = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] {"ID", "Nome"}) {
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

        g.gridx = 0; g.gridy = 0;
        form.add(new JLabel("Nome:"), g);
        g.gridx = 1;
        form.add(txtNome, g);

        JPanel botoes = new JPanel();
        botoes.add(btnSalvar);
        botoes.add(btnEditar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);
        g.gridx = 1; g.gridy = 1;
        form.add(botoes, g);

        btnSalvar.addActionListener(evt -> btnSalvarActionPerformed());
        btnEditar.addActionListener(evt -> btnEditarActionPerformed());
        btnExcluir.addActionListener(evt -> btnExcluirActionPerformed());
        btnLimpar.addActionListener(evt -> limpar());

        setLayout(new BorderLayout());
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tblCadastrados), BorderLayout.CENTER);

        setSize(520, 400);
    }

    // Botão Salvar Novo: lê o formulário e chama o create do DAO
    private void btnSalvarActionPerformed() {
        CategoriaProcedimento minhaCategoria = new CategoriaProcedimento();
        minhaCategoria.setNome(txtNome.getText());

        CategoriaProcedimentoDAO dao = new CategoriaProcedimentoDAO();
        dao.create(minhaCategoria);

        limpar();
        preencherTabela();
    }

    // Ao clicar numa linha da tabela: busca o registro (read por id) e preenche o formulário
    private void tblCadastradosMouseClicked() {
        int linha = tblCadastrados.getSelectedRow();

        if(linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();

            CategoriaProcedimentoDAO dao = new CategoriaProcedimentoDAO();
            minhaCategoria = dao.read(Integer.parseInt(id));

            txtNome.setText(minhaCategoria.getNome());

            btnSalvar.setEnabled(false);
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
        }
    }

    // Botão Editar: atualiza o objeto selecionado e chama o update do DAO
    private void btnEditarActionPerformed() {
        minhaCategoria.setNome(txtNome.getText());

        CategoriaProcedimentoDAO dao = new CategoriaProcedimentoDAO();
        dao.update(minhaCategoria);

        limpar();
        preencherTabela();
    }

    // Botão Excluir: pede confirmação e chama o destroy do DAO
    private void btnExcluirActionPerformed() {
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir esta Categoria?");

        if(opcao == JOptionPane.YES_OPTION) {
            CategoriaProcedimentoDAO dao = new CategoriaProcedimentoDAO();
            dao.destroy(minhaCategoria);

            limpar();
            preencherTabela();
        }
    }
}
