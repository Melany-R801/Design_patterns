package softintermedio;

public abstract class Softintermedio {
    private Softintermedio next;

    public static Softintermedio link(Softintermedio primero, Softintermedio... cadena) {
        Softintermedio cabeza = primero;
        for (Softintermedio siguiente : cadena) {
            cabeza.next = siguiente;
            cabeza = siguiente;
        }
        return primero;
    }

    public abstract boolean check(String correo, String contraseña);

    protected boolean checkNext(String correo, String contraseña) {
        if (next == null) {
            return true;
        }
        return next.check(correo, contraseña);
    }
}
