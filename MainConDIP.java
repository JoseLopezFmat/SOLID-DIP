// 1. La Abstracción (El enchufe universal)
interface Encendible {
    void encender();
    void apagar();
}

// 2. Módulos de bajo nivel (Implementan la interfaz)
class Bombilla implements Encendible {
    public void encender() { System.out.println("Luz encendida"); }
    public void apagar() { System.out.println("Luz apagada"); }
}

class Ventilador implements Encendible {
    public void encender() { System.out.println("Ventilador girando"); }
    public void apagar() { System.out.println("Ventilador detenido"); }
}

// 3. Módulo de alto nivel (Ahora depende de la abstracción)
class Interruptor {
    private Encendible dispositivo;

    // INYECCIÓN DE DEPENDENCIA:
    // Le pasamos el dispositivo desde fuera. Al interruptor no le importa qué es.
    public Interruptor(Encendible dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void presionar() {
        dispositivo.encender();
    }
}

// 4. Uso
public class MainConDIP {
    public static void main(String[] args) {
        Bombilla foco = new Bombilla();
        Ventilador abanico = new Ventilador();

        // El mismo interruptor sirve para ambos
        Interruptor i1 = new Interruptor(foco);
        Interruptor i2 = new Interruptor(abanico);

        i1.presionar(); // Enciende luz
        i2.presionar(); // Enciende ventilador
    }
}