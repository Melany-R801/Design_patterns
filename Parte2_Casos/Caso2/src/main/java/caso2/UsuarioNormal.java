package caso2;

// La Subclase Usuario Normal
class UsuarioNormal extends Usuario {
    public UsuarioNormal(String nombre) {
        super(nombre);
    }

    @Override
    public void mostrarTipo() {
        System.out.println(nombre + " es un Usuario Normal.");
    }
}
