package Main2;

import softintermedio.*;
import server.Server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main2 {
    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private static Server server;

    private static void init() {
        server = new Server();
        server.register("admin@ejemplo.com", "admin123");
        server.register("usuario@ejemplo.com", "usuario123");

        Softintermedio cadena = Softintermedio.link(
            new SoftiLimitacion(2),
            new SoftiUserExist(server),
            new SoftiCheckRoles()
        );

        server.setMiddleware(cadena);
    }

    public static void main(String[] args) throws IOException {
        init();

        boolean accesoConcedido;
        do {
            System.out.print("Ingrese su correo electrónico: ");
            String correo = reader.readLine();
            System.out.print("Ingrese su contraseña: ");
            String contraseña = reader.readLine();
            accesoConcedido = server.logIn(correo, contraseña);
        } while (!accesoConcedido);
    }
    
}
