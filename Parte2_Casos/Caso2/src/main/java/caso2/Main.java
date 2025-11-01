package caso2;

public class Main {
//Ejemplo de uso del código
    public static void main(String[] args) {
        UsuarioFactory factory = new UsuarioFactory();

        Usuario u1 = factory.crearUsuario("normal", "Susana Oria");
        Usuario u2 = factory.crearUsuario("admin", "Aitor Menta");
        Usuario u3 = factory.crearUsuario("invitado", "Elvis Nieto");

        u1.mostrarTipo();
        u2.mostrarTipo();
        u3.mostrarTipo();
    }
    
}
