package remotos;

import vehiculos.Vehiculo;

public class RemotoBasico implements Remoto{
    protected Vehiculo vehiculo;

    public RemotoBasico() {}

    public RemotoBasico(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public void togglePower() {
        System.out.println("Remoto: encender/apagar");
        if (vehiculo.isOn()) {
            vehiculo.turnOff();
        } else {
            vehiculo.turnOn();
        }
    }

    @Override
    public void speedUp() {
        System.out.println("Remoto: acelerar");
        vehiculo.setSpeed(vehiculo.getSpeed() + 10);
    }

    @Override
    public void speedDown() {
        System.out.println("Remoto: bajar la velocidad");
        vehiculo.setSpeed(vehiculo.getSpeed() - 10);
    }

    @Override
    public void gearUp() {
        System.out.println("Remoto: prepararse");
        vehiculo.setGear(vehiculo.getGear() + 1);
    }

    @Override
    public void gearDown() {
        System.out.println("Remoto: bajar la marcha");
        vehiculo.setGear(vehiculo.getGear() - 1);
    }
}
