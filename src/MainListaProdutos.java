import java.util.ArrayList;

public class MainListaProdutos {
    static void main() {
        Produtos2 p1 = new Produtos2("Geladeira",2500);
        Produtos2 p2 = new Produtos2("Cama",3200);
        Produtos2 p3 = new Produtos2("Mesa",1500);
        Produtos2 p4 = new Produtos2("PC",7000);

        ArrayList<Produtos2> listaProdutos = new ArrayList<>();
        listaProdutos.add(p1);
        listaProdutos.add(p2);
        listaProdutos.add(p3);
        listaProdutos.add(p4);

        double somaPrecos = 0;
        for (Produtos2 produto : listaProdutos){
            somaPrecos =+ produto.preco;
        }

        double precoMedio = somaPrecos / listaProdutos.size();
        System.out.println("Média dos Preços dos Produtos : " + precoMedio);

    }
}
