package caso3;

// La clase Adaptador que conecta la Interfaz con la librería externa
public class Adaptador implements Interfaz {
    private LibreriaExterna externa;

    public Adaptador() {
        externa = new LibreriaExterna();
    }

    @Override
    public void ejecutar() {
        // Aquí se traduce la llamada a la librería externa
        externa.metodoExterno();
    }
}
