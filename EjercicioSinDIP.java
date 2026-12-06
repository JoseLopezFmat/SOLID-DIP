// Clase de Bajo Nivel (Detalle)
class Email {
    public void enviarMensaje(String mensaje) {
        System.out.println("ENVIANDO EMAIL: " + mensaje);
    }
}

// Clase de Alto Nivel (Lógica de Negocio)
class Monitor {
    // VIOLACIÓN: El Monitor está "casado" con Email.
    private Email email;

    public Monitor() {
        // VIOLACIÓN: Creamos la dependencia dentro del constructor.
        this.email = new Email();
    }

    public void detectarError() {
        // Lógica simulada...
        System.out.println("¡Error detectado en el servidor!");
        email.enviarMensaje("El servidor se está quemando");
    }
}

public class EjercicioSinDIP {
    public static void main(String[] args) {
        Monitor monitor = new Monitor();
        monitor.detectarError();
    }
}