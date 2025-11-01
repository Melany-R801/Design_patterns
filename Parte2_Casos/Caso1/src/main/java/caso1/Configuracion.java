package caso1;

// Patrón Singleton: donde solo puede existir una instancia de Configuracion
public class Configuracion {
    // La instancia única (que es estática)
    private static Configuracion instancia = null;
    private String configValor;

    // El constructor privado: que impide crear objetos desde fuera
    private Configuracion() {
        configValor = "Valor por defecto";
    }

    // El método público estático para obtener la instancia única
    public static Configuracion getInstancia() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public String getConfigValor() {
        return configValor;
    }

    public void setConfigValor(String valor) {
        this.configValor = valor;
    }
}
