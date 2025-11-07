
package view;

import model.NotaVenda;
import model.Produto;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main extends JFrame {
    private NotaVenda nota;
    private List<Produto> produtos;
    
    private JComboBox<String> comboProducts;
    private JSpinner spinnerQtd;
    private JTextArea areaResultado;
    private JButton btnAdicionar;
    private JButton btnFinalizar;

    public Main() {
        // Configurar janela
        setTitle("Nota de Venda");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Inicializar dados
        nota = new NotaVenda();
        inicializarProdutos();
        
        // Criar componentes
        criarInterface();
    }

    private void inicializarProdutos() {
        produtos = new ArrayList<>();
        produtos.add(new Produto("Arroz 5kg", 25.90));
        produtos.add(new Produto("Feijão 1kg", 8.50));
        produtos.add(new Produto("Óleo de Soja", 7.20));
    }

    private void criarInterface() {
        JPanel painel = new JPanel();
        painel.setLayout(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // ===== PAINEL SUPERIOR (Entrada) =====
        JPanel painelEntrada = new JPanel(new GridLayout(3, 2, 5, 5));
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Adicionar Produto"));
        
        // Linha 1: Produto
        painelEntrada.add(new JLabel("Produto:"));
        comboProducts = new JComboBox<>();
        for (Produto p : produtos) {
            comboProducts.addItem(p.getNome() + " - R$ " + String.format("%.2f", p.getPreco()));
        }
        painelEntrada.add(comboProducts);
        
        // Linha 2: Quantidade
        painelEntrada.add(new JLabel("Quantidade:"));
        spinnerQtd = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        painelEntrada.add(spinnerQtd);
        
        // Linha 3: Botões
        btnAdicionar = new JButton("Adicionar");
        btnAdicionar.addActionListener(e -> adicionarProduto());
        painelEntrada.add(btnAdicionar);
        
        btnFinalizar = new JButton("Finalizar");
        btnFinalizar.addActionListener(e -> finalizarVenda());
        painelEntrada.add(btnFinalizar);
        
        // ===== PAINEL CENTRAL (Resultado) =====
        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Courier New", Font.PLAIN, 11));
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Itens da Venda"));
        
        // Montar painel principal
        painel.add(painelEntrada, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);
        
        add(painel);
    }

    private void adicionarProduto() {
        int indice = comboProducts.getSelectedIndex();
        Produto selecionado = produtos.get(indice);
        int qtd = (int) spinnerQtd.getValue();
        
        nota.adicionarItem(selecionado, qtd);
        atualizarResultado();
        
        JOptionPane.showMessageDialog(this, "Produto adicionado!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    private void atualizarResultado() {
        StringBuilder sb = new StringBuilder();
        sb.append("ITENS DA VENDA:\n");
        sb.append("================================\n");
        
        for (var item : nota.getItens()) {
            sb.append(String.format("%s\n", item.getProduto().getNome()));
            sb.append(String.format("  Qtd: %d | R$ %.2f\n", 
                item.getQuantidade(), 
                item.getSubtotal()));
        }
        
        sb.append("================================\n");
        sb.append(String.format("TOTAL: R$ %.2f\n", nota.getTotal()));
        
        areaResultado.setText(sb.toString());
    }

    private void finalizarVenda() {
        if (nota.getItens().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Adicione produtos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        nota.exibirNota();
        
        JOptionPane.showMessageDialog(this, 
            String.format("Venda finalizada!\nTotal: R$ %.2f", nota.getTotal()), 
            "Sucesso", 
            JOptionPane.INFORMATION_MESSAGE);
        
        nota = new NotaVenda();
        areaResultado.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
