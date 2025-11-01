package caso2;

// La Subclase Usuario Admin
class UsuarioAdmin extends Usuario {
    public UsuarioAdmin(String nombre) {
        super(nombre);
    }

    @Override
    public void mostrarTipo() {
        System.out.println(nombre + " es un Administrador.");
    }
}
