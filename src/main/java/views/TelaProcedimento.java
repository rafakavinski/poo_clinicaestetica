package views;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.bean.CategoriaProcedimento;
import model.bean.Procedimento;
import model.dao.CategoriaProcedimentoDAO;
import model.dao.ProcedimentoDAO;

/** Tela de gerenciamento de Procedimentos (CRUD com FK de Categoria). */
public class TelaProcedimento extends JInternalFrame {

    // Objeto selecionado na tabela (usado nos botões Editar e Excluir)
    private Procedimento meuProcedimento;

    // Campos de texto do formulário
    private JTextField txtNome;
    private JTextField txtDescricao;
    private JTextField txtDuracao;
    private JTextField txtPreco;
    // Caixa de seleção (combo): o usuário escolhe um item, que vira a chave estrangeira
    private JComboBox<CategoriaProcedimento> cmbCategoria;
    // Botões da tela
    private JButton btnSalvar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    // Tabela que mostra os registros cadastrados
    private JTable tblCadastrados;

    // Construtor: monta a tela e carrega os dados do banco ao abrir
    public TelaProcedimento() {
        initComponents();

        preencherTabela();
        preencherComboCategoria();
        limpar();
    }

    // Limpa o formulário e volta a tela ao estado inicial (só Salvar Novo ativo)
    public void limpar() {
        txtNome.setText("");
        txtDescricao.setText("");
        txtDuracao.setText("");
        txtPreco.setText("");
        if(cmbCategoria.getItemCount() > 0) {
            cmbCategoria.setSelectedIndex(0);
        }

        tblCadastrados.clearSelection();

        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
        txtNome.requestFocus();
    }

    // Busca os registros no banco (via DAO) e mostra na tabela
    public void preencherTabela() {
        DefaultTableModel dtm = (DefaultTableModel) tblCadastrados.getModel();
        ProcedimentoDAO dao = new ProcedimentoDAO();

        dtm.setRowCount(0);

        for(Procedimento p : dao.read()) {
            dtm.addRow(new Object[] {
                p.getId(),
                p.getNome(),
                p.getDuracaoMinutos(),
                p.getPreco(),
                p.getCategoria()
            });
        }
    }

    // Método para preencher o combobox de Categoria
    public void preencherComboCategoria() {
        CategoriaProcedimentoDAO dao = new CategoriaProcedimentoDAO();

        for(CategoriaProcedimento c : dao.read()) {
            cmbCategoria.addItem(c);
        }
    }

    // Monta a tela: cria os componentes, organiza o layout e liga os botões às ações
    private void initComponents() {
        setTitle("Gerenciar Procedimentos");
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        txtNome = new JTextField(25);
        txtDescricao = new JTextField(25);
        txtDuracao = new JTextField(8);
        txtPreco = new JTextField(8);
        cmbCategoria = new JComboBox<>();
        btnSalvar = new JButton("Salvar Novo");
        btnEditar = new JButton("Editar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");

        tblCadastrados = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] {"ID", "Nome", "Duração (min)", "Preço", "Categoria"}) {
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
        adicionar(form, g, "Descrição:", txtDescricao, 1);
        adicionar(form, g, "Duração (min):", txtDuracao, 2);
        adicionar(form, g, "Preço (R$):", txtPreco, 3);
        adicionar(form, g, "Categoria:", cmbCategoria, 4);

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

        setSize(660, 520);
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
    private boolean preencherObjeto(Procedimento p) {
        try {
            p.setNome(txtNome.getText());
            p.setDescricao(txtDescricao.getText());
            p.setDuracaoMinutos(Integer.parseInt(txtDuracao.getText().trim()));
            p.setPreco(Double.parseDouble(txtPreco.getText().trim().replace(',', '.')));
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Duração e Preço devem ser números válidos.");
            return false;
        }

        // Para a associação com Categoria
        CategoriaProcedimento categoria = (CategoriaProcedimento) cmbCategoria.getSelectedItem();
        if(categoria == null) {
            JOptionPane.showMessageDialog(this, "Cadastre ao menos uma Categoria no banco de dados.");
            return false;
        }
        p.setCategoria(categoria);
        return true;
    }

    // Botão Salvar Novo: lê o formulário e chama o create do DAO
    private void btnSalvarActionPerformed() {
        meuProcedimento = new Procedimento();

        if(preencherObjeto(meuProcedimento)) {
            ProcedimentoDAO dao = new ProcedimentoDAO();
            dao.create(meuProcedimento);

            limpar();
            preencherTabela();
        }
    }

    // Ao clicar numa linha da tabela: busca o registro (read por id) e preenche o formulário
    private void tblCadastradosMouseClicked() {
        int linha = tblCadastrados.getSelectedRow();

        if(linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();
            ProcedimentoDAO dao = new ProcedimentoDAO();

            meuProcedimento = dao.read(Integer.parseInt(id));

            txtNome.setText(meuProcedimento.getNome());
            txtDescricao.setText(meuProcedimento.getDescricao());
            txtDuracao.setText(String.valueOf(meuProcedimento.getDuracaoMinutos()));
            txtPreco.setText(String.valueOf(meuProcedimento.getPreco()));
            // Para pré-selecionar a Categoria
            cmbCategoria.setSelectedItem(meuProcedimento.getCategoria());

            btnSalvar.setEnabled(false);
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
        }
    }

    // Botão Editar: atualiza o objeto selecionado e chama o update do DAO
    private void btnEditarActionPerformed() {
        if(preencherObjeto(meuProcedimento)) {
            ProcedimentoDAO dao = new ProcedimentoDAO();
            dao.update(meuProcedimento);

            limpar();
            preencherTabela();
        }
    }

    // Botão Excluir: pede confirmação e chama o destroy do DAO
    private void btnExcluirActionPerformed() {
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este Procedimento?");

        if(opcao == JOptionPane.YES_OPTION) {
            ProcedimentoDAO dao = new ProcedimentoDAO();
            dao.destroy(meuProcedimento);

            limpar();
            preencherTabela();
        }
    }
}
