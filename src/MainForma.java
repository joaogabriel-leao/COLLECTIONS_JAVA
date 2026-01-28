import java.util.ArrayList;

public class MainForma {
    static void main() {

        Circulo c1 = new Circulo(5);
        Circulo c2 = new Circulo(6);
        Circulo c3 = new Circulo(8);

        Quadrado q1 = new Quadrado(5);
        Quadrado q2 = new Quadrado(8);
        Quadrado q3 = new Quadrado(10);

        ArrayList<Forma> listaDeFormas = new ArrayList<>();
        listaDeFormas.add(c1);
        listaDeFormas.add(c2);
        listaDeFormas.add(c3);
        listaDeFormas.add(q1);
        listaDeFormas.add(q2);
        listaDeFormas.add(q3);

        for (Forma forma : listaDeFormas) {
            forma.calcularArea();
        }

    }
}
