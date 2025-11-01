package caso2;

// La Subclase Usuario Invitado
class UsuarioInvitado extends Usuario {
    public UsuarioInvitado(String nombre) {
        super(nombre);
    }

    @Override
    public void mostrarTipo() {
        System.out.println(nombre + " es un Usuario Invitado.");
    }
}
