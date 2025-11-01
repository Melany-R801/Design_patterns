package fabricas;

import botones.Boton;
import botones.BotonWindows;
import casillas.Casilla;
import casillas.CasillaWindows;

public class FabricaWindows implements FabricaGUI {

    @Override
    public Boton crearBoton() {
        return new BotonWindows();
    }

    @Override
    public Casilla crearCasilla() {
        return new CasillaWindows();
    }
}
