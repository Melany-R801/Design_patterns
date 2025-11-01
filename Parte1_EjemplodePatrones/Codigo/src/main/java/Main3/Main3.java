package Main3;

import app.Aplicacion;
import fabricas.FabricaGUI;
import fabricas.FabricaMacOS;
import fabricas.FabricaWindows;

public class Main3 {

    private static Aplicacion configurarAplicacion() {
        Aplicacion app;
        FabricaGUI fabrica;

        String nombreSO = System.getProperty("os.name").toLowerCase();

        if (nombreSO.contains("mac")) {
            fabrica = new FabricaMacOS();
        } else {
            fabrica = new FabricaWindows();
        }

        app = new Aplicacion(fabrica);
        return app;
    }

    public static void main(String[] args) {
        Aplicacion app = configurarAplicacion();
        app.dibujarInterfaz();
    }
}
