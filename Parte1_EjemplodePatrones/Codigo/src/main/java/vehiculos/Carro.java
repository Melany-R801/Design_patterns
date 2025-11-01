package vehiculos;

public class Carro implements Vehiculo {
    private boolean on = false;
    private int speed = 0;
    private int gear = 1;

    @Override
    public boolean isOn() {
        return on;
    }

    @Override
    public void turnOn() {
        on = true;
    }

    @Override
    public void turnOff() {
        on = false;
        speed = 0;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void setSpeed(int speed) {
        if (speed < 0) this.speed = 0;
        else this.speed = Math.min(speed, 200);
    }

    @Override
    public int getGear() {
        return gear;
    }

    @Override
    public void setGear(int gear) {
        if (gear < 1) this.gear = 1;
        else this.gear = Math.min(gear, 6);
    }

    @Override
    public void printStatus() {
        System.out.println("------------------------------------");
        System.out.println("| Soy un carro.");
        System.out.println("| Estoy " + (on ? "on" : "off"));
        System.out.println("| Velocidad actual: " + speed + " km/h");
        System.out.println("| Equipo actual: " + gear);
        System.out.println("------------------------------------\n");
    }
}
