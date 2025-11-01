package server;

import softintermedio.Softintermedio;
import java.util.HashMap;
import java.util.Map;

public class Server {
    private Map<String, String> usuarios = new HashMap<>();
    private Softintermedio softintermedio;

    public void setMiddleware(Softintermedio softintermedio) {
        this.softintermedio = softintermedio;
    }

    public boolean logIn(String correo, String contraseña) {
        if (softintermedio.check(correo, contraseña)) {
            System.out.println("¡Autenticacion exitosa! Acceso concedido.");
            return true;
        }
        return false;
    }

    public void register(String correo, String contraseña) {
        usuarios.put(correo, contraseña);
    }

    public boolean hasEmail(String correo) {
        return usuarios.containsKey(correo);
    }

    public boolean isValidPassword(String correo, String contraseña) {
        return usuarios.get(correo).equals(contraseña);
    }
}

