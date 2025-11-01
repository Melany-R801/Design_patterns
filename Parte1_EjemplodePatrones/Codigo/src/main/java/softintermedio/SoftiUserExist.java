package softintermedio;

import server.Server;

public class SoftiUserExist extends Softintermedio {
    private Server server;

    public SoftiUserExist(Server server) {
        this.server = server;
    }

    @Override
    public boolean check(String correo, String contraseña) {
        if (!server.hasEmail(correo)) {
            System.out.println("¡Este correo no esta registrado!");
            return false;
        }
        if (!server.isValidPassword(correo, contraseña)) {
            System.out.println("¡Contraseña incorrecta!");
            return false;
        }
        return checkNext(correo, contraseña);
    }
}
