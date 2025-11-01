package caso2;

// La clase base
public abstract class Usuario {
    protected String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Este es el método que varía según el tipo de usuario
    public abstract void mostrarTipo();
}
