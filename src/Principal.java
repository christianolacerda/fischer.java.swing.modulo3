import javax.swing.*;
import java.awt.*;
import javax.swing.tree.DefaultMutableTreeNode;

public class Principal extends JFrame {

    public Principal() {
        // Configurações da Janela Principal
        setTitle("Interface gráfica Java Swing");
        setSize(600, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Painel principal com barra de rolagem
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(new BoxLayout(painelPrincipal, BoxLayout.Y_AXIS));
        JScrollPane scroll = new JScrollPane(painelPrincipal);
        add(scroll);

        // Adicionando os itens conforme o wireframe
        painelPrincipal.add(criarItemA()); // Nome
        painelPrincipal.add(criarItemB()); // Resumo Profissional
        painelPrincipal.add(criarItemC()); // Sexo
        painelPrincipal.add(criarItemD()); // Cores Preferidas
        painelPrincipal.add(criarItemE()); // Botões
        painelPrincipal.add(criarItemF()); // Tabela de Produtos
        painelPrincipal.add(criarItemG()); // JList (one to five)
        painelPrincipal.add(criarItemH()); // JProgressBar
        painelPrincipal.add(criarItemI()); // JTree

        setVisible(true);
    }

    // a) Nome
    private JPanel criarItemA() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.add(new JLabel("Nome:"));
        p.add(new JTextField(30));
        return p;
    }

    // b) Resumo Profissional
    private JPanel criarItemB() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder("Faça uma resumo de suas atividades profissionais:"));
        p.add(new JScrollPane(new JTextArea(4, 40)));
        return p;
    }

    // c) Sexo
    private JPanel criarItemC() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.add(new JLabel("Sexo:"));
        JRadioButton masc = new JRadioButton("Masculino");
        JRadioButton fem = new JRadioButton("Feminino");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(masc); grupo.add(fem);
        p.add(masc); p.add(fem);
        return p;
    }

    // d) Cores preferidas
    private JPanel criarItemD() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.add(new JLabel("Cores preferidas:"));
        p.add(new JCheckBox("Azul"));
        p.add(new JCheckBox("Preto"));
        p.add(new JCheckBox("Amarelo"));
        p.add(new JCheckBox("Verde"));
        return p;
    }

    // e) Botões Cancelar, Salvar, Enviar
    private JPanel criarItemE() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER));
        p.add(new JButton("Cancelar"));
        p.add(new JButton("Salvar"));
        p.add(new JButton("Enviar"));
        return p;
    }

    // f) Tabela de Produtos
    private JPanel criarItemF() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder("Tabela de Produtos"));
        String[] colunas = {"Código", "Produto", "Descrição"};
        Object[][] dados = {
            {"1123", "Pendrive", "32GB"},
            {"2323", "HD SSD", "256 GB"},
            {"3333", "Memória RAM", "16GB"},
            {"2344", "CPU", "i7"}
        };
        p.add(new JScrollPane(new JTable(dados, colunas)));
        return p;
    }

    // g) JList
    private JPanel criarItemG() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] lista = {"one", "two", "three", "four", "five"};
        p.add(new JScrollPane(new JList<>(lista)));
        return p;
    }

    // h) Barra de Progresso
    private JPanel criarItemH() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createTitledBorder("Progress..."));
        p.add(new JLabel("Running a Long Task - Completed 43%"));
        JProgressBar bar = new JProgressBar();
        bar.setValue(43);
        p.add(bar);
        p.add(new JButton("Cancel"));
        return p;
    }

    // i) Árvore (JTree)
    private JPanel criarItemI() {
        JPanel p = new JPanel(new BorderLayout());
        DefaultMutableTreeNode raiz = new DefaultMutableTreeNode("The Java Series");
        DefaultMutableTreeNode pasta1 = new DefaultMutableTreeNode("Books for Java I");
        pasta1.add(new DefaultMutableTreeNode("The Java Virtual Machine"));
        pasta1.add(new DefaultMutableTreeNode("The Java Language"));
        raiz.add(pasta1);
        p.add(new JTree(raiz));
        return p;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Principal());
    }
}