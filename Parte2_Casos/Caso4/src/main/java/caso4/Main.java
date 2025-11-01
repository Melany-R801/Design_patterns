package caso4;

public class Main {
//Ejemplo de uso del código
    public static void main(String[] args) {
        Animal animalBase = new Animal();

        Animal perro = new LadradorDecorator(animalBase);
        Animal gato = new MaulladorDecorator(animalBase);

        System.out.println("Animal base:");
        animalBase.hacerSonido();

        System.out.println("\nAnimal decorado como perro:");
        perro.hacerSonido();

        System.out.println("\nAnimal decorado como gato:");
        gato.hacerSonido();
    }
    
}
