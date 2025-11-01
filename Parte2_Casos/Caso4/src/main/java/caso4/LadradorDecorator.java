package caso4;

// El Decorador concreto 1: este añade el ladrido
class LadradorDecorator extends AnimalDecorator {
    public LadradorDecorator(Animal animal) {
        super(animal);
    }

    @Override
    public void hacerSonido() {
        super.hacerSonido();
        System.out.println("Guau guau!");
    }
}
