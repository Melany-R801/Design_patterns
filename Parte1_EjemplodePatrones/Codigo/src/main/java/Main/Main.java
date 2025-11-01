package Main;

import vehiculos.*;
import remotos.*;

public class Main {
    public static void main(String[] args) {
        testVehiculo(new Carro());
        testVehiculo(new Motocicleta());
    }

    public static void testVehiculo(Vehiculo vehiculo) {
        System.out.println("=== Tests con control remoto basico ===");
        RemotoBasico remotoBasico = new RemotoBasico(vehiculo);
        remotoBasico.togglePower();
        remotoBasico.speedUp();
        remotoBasico.gearUp();
        vehiculo.printStatus();

        System.out.println("=== Tests con control remoto avanzado ===");
        RemotoAvanzado remotoAvanzado = new RemotoAvanzado(vehiculo);
        remotoAvanzado.togglePower();
        remotoAvanzado.turboBoost();
        remotoAvanzado.emergencyStop();
        vehiculo.printStatus();
    }
    
}
