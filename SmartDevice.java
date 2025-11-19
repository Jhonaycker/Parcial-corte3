public abstract class SmartDevice {


    protected int idDispositivo;
    protected String nombreDev;
    protected boolean encendido;


    public SmartDevice(int id, String nombre) {
        this.idDispositivo = id;
        this.nombreDev = nombre;
        this.encendido = false;
    }


    public abstract void encender();
    public abstract void apagar();
    public abstract void mostrarEstado();


    //profe este coso hasta lo pase por un detector de IA y aun me dice que lo hice en IA no se que hacer ajjaja
}
