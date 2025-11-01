package caso2;

// La clase Factory
public class UsuarioFactory {
    public Usuario crearUsuario(String tipo, String nombre) {
        if (tipo.equalsIgnoreCase("normal")) {
            return new UsuarioNormal(nombre);
        } else if (tipo.equalsIgnoreCase("admin")) {
            return new UsuarioAdmin(nombre);
        } else if (tipo.equalsIgnoreCase("invitado")) {
            return new UsuarioInvitado(nombre);
        }
        return null;
    }
}
