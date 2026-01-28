public class Circulo implements Forma{
    double raio;
    double Pi;

    public Circulo(double raio){
        this.raio = raio;
        this.Pi = 3.14;
    }

    @Override
    public void calcularArea() {
        double area = Pi * (raio * raio);
        System.out.println("Área do Círculo : " + area);
    }

}
