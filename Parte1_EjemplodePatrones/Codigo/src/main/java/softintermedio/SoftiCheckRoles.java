package softintermedio;

public class SoftiCheckRoles extends Softintermedio{
    @Override
    public boolean check(String correo, String contraseña) {
        if (correo.equals("admin@ejemplo.com")) {
            System.out.println("¡Bienvenido, administrador!");
            return true;
        }
        System.out.println("¡Bienvenido, usuario!");
        return checkNext(correo, contraseña);
    }
}
