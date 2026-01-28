import java.util.ArrayList;

public class MainPessoa {
    static void main() {
        Pessoa p1 = new Pessoa();

        p1.setNome("Joao Gabriel");
        p1.setIdade(19);

        Pessoa p2 = new Pessoa();
        p2.setNome("Eduardo");
        p2.setIdade(54);

        Pessoa p3 = new Pessoa();

        p3.setNome("Maria");
        p3.setIdade(24);

        ArrayList<Pessoa> listaDePessoa = new ArrayList<>();
        listaDePessoa.add(p1);
        listaDePessoa.add(p2);
        listaDePessoa.add(p3);
        System.out.println("<---------------------------------------->");
        System.out.println("Primeira pessoa da Lista : " + listaDePessoa.get(0).getNome());
        System.out.println("<---------------------------------------->");
        System.out.println("Tamanho da Lista : " + listaDePessoa.size());
        System.out.println("<---------------------------------------->");
        System.out.println("Lista completa a seguir : ");
        System.out.println(listaDePessoa);
    }

}
