public class ContaBancaria {
    int numConta;
    double saldo;

    public ContaBancaria(int numConta , double saldo){
        this.numConta = numConta;
        this.saldo = saldo;
    }

    public String toString(){
        return "Numero Conta : " + numConta + "(R$ "+ saldo + ")";
    }

}
