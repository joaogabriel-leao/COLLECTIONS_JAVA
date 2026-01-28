import java.util.ArrayList;

public class MainListaDeNomes {
    static void main() {
        ArrayList<String> listaNomes = new ArrayList<>();

        listaNomes.add("João");
        listaNomes.add("Maria");
        listaNomes.add("Pedro");
        listaNomes.add("Marcos");
        listaNomes.add("Eduardo");

        for (String nome : listaNomes) {
            System.out.println(nome);
        }

    }
}
