public class MainAnimal {
    static void main() {
        Animal animal = new Cachorro("Sherlock",8,"Shitzu");

        if (animal instanceof Cachorro cachorro){
            System.out.println("Nome do cachorro : " + cachorro.nome);
        }else{
            System.out.println("O objeto não é um cachorro");
        }

    }
}
