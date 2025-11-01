package fabricas;

import botones.Boton;
import botones.BotonMacOS;
import casillas.Casilla;
import casillas.CasillaMacOS;

public class FabricaMacOS implements FabricaGUI {

    @Override
    public Boton crearBoton() {
        return new BotonMacOS();
    }

    @Override
    public Casilla crearCasilla() {
        return new CasillaMacOS();
    }
}
