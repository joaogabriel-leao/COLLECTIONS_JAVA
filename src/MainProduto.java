import java.util.ArrayList;

public class MainProduto {
    static void main() {
        Produto p1 = new Produto("Video Game",3500,2);
        Produto p2 = new Produto("Geladeira ",3000,3);
        Produto p3 = new Produto("Tv",3500,4);
        ProdutoPerecivel produtoPerecivel = new ProdutoPerecivel("Queijo quoalho",20,3,"30/01/2026");
        ArrayList<Produto> listaDeProdutos = new ArrayList<>();
        listaDeProdutos.add(p1);
        listaDeProdutos.add(p2);
        listaDeProdutos.add(p3);

        System.out.println("Tamanho da Lista : " + listaDeProdutos.size());
        System.out.println("Último produto : " + listaDeProdutos.get(2).getNome());

        System.out.println("Lista de produtos : ");
        System.out.println("<--------------------------->");
        System.out.println(listaDeProdutos);
        System.out.println(produtoPerecivel);
    }
}
