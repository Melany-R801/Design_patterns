package app;

import botones.Boton;
import casillas.Casilla;
import fabricas.FabricaGUI;

public class Aplicacion {
    private Boton boton;
    private Casilla casilla;

    public Aplicacion(FabricaGUI fabrica) {
        boton = fabrica.crearBoton();
        casilla = fabrica.crearCasilla();
    }

    public void dibujarInterfaz() {
        boton.dibujar();
        casilla.dibujar();
    }
}
