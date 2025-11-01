package caso4;

// El Decorador concreto 2: este añade el maullido
class MaulladorDecorator extends AnimalDecorator {
    public MaulladorDecorator(Animal animal) {
        super(animal);
    }

    @Override
    public void hacerSonido() {
        super.hacerSonido();
        System.out.println("Miau miau!");
    }
}
