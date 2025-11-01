package remotos;

import vehiculos.Vehiculo;

public class RemotoAvanzado extends RemotoBasico{
    public RemotoAvanzado(Vehiculo vehiculo) {
        super.vehiculo = vehiculo;
    }

    public void turboBoost() {
        System.out.println("Remoto: turbo boost activado");
        vehiculo.setSpeed(vehiculo.getSpeed() + 50);
    }

    public void emergencyStop() {
        System.out.println("Remoto: parada de emergencia");
        vehiculo.setSpeed(0);
    }
}

