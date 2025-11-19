public class SmartLight extends SmartDevice {

    private int brillo;

    public SmartLight(int id, String nombre, int brillo) {
        super(id, nombre);
        this.brillo = brillo;
    }

    @Override
    public void encender() {
        encendido = true;
        System.out.println(nombreDev + "Encendido, brillo: " + brillo);
    }

    @Override
    public void apagar() {
        encendido = false;
        System.out.println(nombreDev + " se apago");
    }

    @Override
    public void mostrarEstado() {
        System.out.println("SmartLight " + nombreDev + " Estado: " + (encendido ? "Encendida" : "Apagada"));
    }

    public void cambiarBrillo(int nuevoBrillo) {
        this.brillo = nuevoBrillo;
        System.out.println("Brillo de " + nombreDev + " ajustado a " + nuevoBrillo);
    }

    //igual
}
