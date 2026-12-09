package views;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

/** Tela principal: menu + JDesktopPane (painelPrincipal) onde abrem as telas internas. */
public class TelaPrincipal extends JFrame {

    // Painel onde as telas internas (JInternalFrame) são abertas
    private JDesktopPane painelPrincipal;
    // Componentes do menu
    private JMenuBar jMenuBar1;
    private JMenu menuArquivo;
    private JMenuItem menuArquivoSair;
    private JMenu menuGerenciar;
    private JMenuItem menuGerenciarCliente;
    private JMenuItem menuGerenciarProfissional;
    private JMenuItem menuGerenciarProcedimento;
    private JMenuItem menuGerenciarCategoria;
    private JMenuItem menuGerenciarAgendamento;

    // Construtor: monta a tela e carrega os dados do banco ao abrir
    public TelaPrincipal() {
        initComponents();
        setExtendedState(MAXIMIZED_BOTH);
    }

    // Adiciona uma tela interna ao painel principal e a exibe
    public void abrirTela(JInternalFrame tela) {
        painelPrincipal.add(tela);
        tela.setVisible(true);
    }

    // Monta a tela: cria os componentes, organiza o layout e liga os botões às ações
    private void initComponents() {
        painelPrincipal = new JDesktopPane();
        jMenuBar1 = new JMenuBar();
        menuArquivo = new JMenu("Arquivo");
        menuArquivoSair = new JMenuItem("Sair");
        menuGerenciar = new JMenu("Gerenciar");
        menuGerenciarCliente = new JMenuItem("Cliente");
        menuGerenciarProfissional = new JMenuItem("Profissional");
        menuGerenciarProcedimento = new JMenuItem("Procedimento");
        menuGerenciarCategoria = new JMenuItem("Categoria de Procedimento");
        menuGerenciarAgendamento = new JMenuItem("Agendamento");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Clínica de Estética");
        setContentPane(painelPrincipal);

        menuArquivoSair.addActionListener(evt -> System.exit(0));
        menuArquivo.add(menuArquivoSair);
        jMenuBar1.add(menuArquivo);

        menuGerenciarCliente.addActionListener(evt -> abrirTela(new TelaCliente()));
        menuGerenciar.add(menuGerenciarCliente);

        menuGerenciarProfissional.addActionListener(evt -> abrirTela(new TelaProfissional()));
        menuGerenciar.add(menuGerenciarProfissional);

        menuGerenciarProcedimento.addActionListener(evt -> abrirTela(new TelaProcedimento()));
        menuGerenciar.add(menuGerenciarProcedimento);

        menuGerenciarCategoria.addActionListener(evt -> abrirTela(new TelaCategoria()));
        menuGerenciar.add(menuGerenciarCategoria);

        menuGerenciarAgendamento.addActionListener(evt -> abrirTela(new TelaAgendamento()));
        menuGerenciar.add(menuGerenciarAgendamento);
        jMenuBar1.add(menuGerenciar);

        setJMenuBar(jMenuBar1);
        setSize(900, 600);
    }

    // Ponto de partida do programa: abre a tela principal
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            ex.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}
