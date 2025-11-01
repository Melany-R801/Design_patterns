package caso4;

// La clase decoradora base
public class AnimalDecorator extends Animal {
    protected Animal animal;

    public AnimalDecorator(Animal animal) {
        this.animal = animal;
    }

    @Override
    public void hacerSonido() {
        animal.hacerSonido();
    }
}
