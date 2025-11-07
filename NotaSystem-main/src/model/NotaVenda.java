package model;

import java.util.ArrayList;
import java.util.List;

public class NotaVenda {
    private List<ItemVenda> itens;

    public NotaVenda() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Produto produto, int quantidade) {
        this.itens.add(new ItemVenda(produto, quantidade));
    }

    public List<ItemVenda> getItens() {
        return itens;
    }

    public double getTotal() {
        double total = 0;
        for (ItemVenda item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void exibirNota() {
        System.out.println("\n========== NOTA FISCAL ==========");
        System.out.println("Produto\t\t\tQuantidade\tSubtotal");
        System.out.println("==================================");
        for (ItemVenda item : itens) {
            System.out.printf("%s\t%d\t\tR$ %.2f\n", 
                item.getProduto().getNome(), 
                item.getQuantidade(), 
                item.getSubtotal());
        }
        System.out.println("==================================");
        System.out.printf("TOTAL: R$ %.2f\n", getTotal());
    }
}
