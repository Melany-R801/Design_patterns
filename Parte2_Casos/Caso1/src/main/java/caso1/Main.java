package caso1;

public class Main {
//Ejemplo de uso del código
    public static void main(String[] args) {
        Configuracion c1 = Configuracion.getInstancia();
        Configuracion c2 = Configuracion.getInstancia();

        c1.setConfigValor("Modo oscuro activado");

        System.out.println(c1.getConfigValor());
        System.out.println(c2.getConfigValor()); // Aquí muestra el mismo valor (la misma instancia)
    }
    
}
