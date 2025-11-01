package vehiculos;

public interface Vehiculo {
    boolean isOn();

    void turnOn();

    void turnOff();

    int getSpeed();

    void setSpeed(int speed);

    int getGear();

    void setGear(int gear);

    void printStatus();
}
