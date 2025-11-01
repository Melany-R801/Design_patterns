package softintermedio;

public class SoftiLimitacion extends Softintermedio {
    private int solicitudesPorMinuto;
    private int solicitudes;
    private long tiempoActual;

    public SoftiLimitacion(int solicitudesPorMinuto) {
        this.solicitudesPorMinuto = solicitudesPorMinuto;
        this.tiempoActual = System.currentTimeMillis();
    }

    @Override
    public boolean check(String correo, String contraseña) {
        if (System.currentTimeMillis() > tiempoActual + 60_000) {
            solicitudes = 0;
            tiempoActual = System.currentTimeMillis();
        }

        solicitudes++;

        if (solicitudes > solicitudesPorMinuto) {
            System.out.println("¡Limite de solicitudes excedido! Intentalo mas tarde.");
            Thread.currentThread().stop();
        }
        return checkNext(correo, contraseña);
    }
}
