import java.util.ArrayList;

public class MainContaBancaria {
    static void main() {

        ContaBancaria c1 = new ContaBancaria(234343 , 3000);
        ContaBancaria c2 = new ContaBancaria(3865835 , 5000);
        ContaBancaria c3 = new ContaBancaria(1430434 , 6000);
        ContaBancaria c4 = new ContaBancaria(3444533 , 8000);

        ArrayList<ContaBancaria> listaContaBancaria = new ArrayList<>();
        listaContaBancaria.add(c1);
        listaContaBancaria.add(c2);
        listaContaBancaria.add(c3);
        listaContaBancaria.add(c4);

        ContaBancaria contaMaiorSaldo = listaContaBancaria.get(0);
        for (ContaBancaria conta : listaContaBancaria){
            if (conta.saldo > contaMaiorSaldo.saldo) {
                contaMaiorSaldo = conta;
            }
        }
        System.out.println("Conta de maior saldo: \n " + contaMaiorSaldo);
    }
}
