public class SmartCamera extends SmartDevice {

    private String resolucion;

    public SmartCamera(int id, String nombre, String resolucion) {
        super(id, nombre);
        this.resolucion = resolucion;
    }

    @Override
    public void encender() {
        encendido = true;
        System.out.println(nombreDev + " esta grabando en resolucion " + resolucion);
    }

    @Override
    public void apagar() {
        encendido = false;
        System.out.println(nombreDev + " dejo de grabar.");
    }

    @Override
    public void mostrarEstado() {
        System.out.println("SmartCamera " + nombreDev + " Estado: " + (encendido ? "Encendido" : "Apagado"));
    }

    public void cambiarResolucion(String nuevaRes) {
        this.resolucion = nuevaRes;
        System.out.println("Resolucion cambiada a " + nuevaRes);
    }

    //los 
}
