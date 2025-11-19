import java.util.ArrayList;

public class ControladorCentral {


     public void listarDispositivos() {
        System.out.println("\nLista de dispositivos");
        for (SmartDevice d : dispositivos) {
            System.out.println(d.idDispositivo + "  " + d.nombreDev);
        }
    }

    private ArrayList<SmartDevice> dispositivos;

    public ControladorCentral() {
        dispositivos = new ArrayList<>();
    }

    public void agregarDispositivo(SmartDevice d) {
        dispositivos.add(d);
        System.out.println("Dispositivo agregado: " + d.nombreDev);
    }

    public void eliminarDispositivo(int id) {
        for (int i = 0; i < dispositivos.size(); i++) {
            if (dispositivos.get(i).idDispositivo == id) {
                System.out.println("Dispositivo eliminado: " + dispositivos.get(i).nombreDev);
                dispositivos.remove(i);
                return;
            }
        }
        System.out.println("No se encontro un dispositivo con id " + id);
    }

    public void encenderTodos() {
        System.out.println("\nEncendiendo todos los dispositivos...");
        for (SmartDevice d : dispositivos) {
            d.encender();
        }
    }

    public void apagarTodos() {
        System.out.println("\nApagando todos los dispositivos...");
        for (SmartDevice d : dispositivos) {
            d.apagar();
        }
    }

    public void mostrarEstados() {
        System.out.println("\nEstados actuales de los dispositivos:");
        for (SmartDevice d : dispositivos) {
            d.mostrarEstado();
        }
    }

    //demas
}
