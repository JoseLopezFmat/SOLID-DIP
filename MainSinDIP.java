// 1. Clase de bajo nivel (El detalle concreto)
class Bombilla {
    public void encender() {
        System.out.println("Bombilla encendida.");
    }
}

// 2. Clase de alto nivel (La lógica de negocio)
class Interruptor {
    // VIOLACIÓN DE DIP: Dependencia directa ("Hardcoded")
    // El interruptor conoce la existencia de la clase concreta "Bombilla"
    private Bombilla bombilla;

    public Interruptor() {
        // ¡El interruptor crea la bombilla!
        // Esto es el acoplamiento fuerte. No puedes cambiar la bombilla por otra cosa.
        this.bombilla = new Bombilla();
    }

    public void presionar() {
        System.out.println("Click en el interruptor...");
        // Si quiero encender un ventilador, este código no sirve y tendría que borrarlo.
        bombilla.encender();
    }
}

// 3. Clase Principal para ejecutar
public class MainSinDIP {
    public static void main(String[] args) {
        System.out.println("--- Ejemplo Sin DIP ---");

        // Creamos el interruptor
        Interruptor miInterruptor = new Interruptor();

        // Lo usamos
        miInterruptor.presionar();

        System.out.println("\nProblema: Intenta crear un Interruptor que encienda un Ventilador...");
        System.out.println("Respuesta: ¡No puedes! Tendrías que modificar la clase Interruptor.");
    }
}