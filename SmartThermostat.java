public class SmartThermostat extends SmartDevice {

    private double temperatura;

    public SmartThermostat(int id, String nombre, double temperaturaInicial) {
        super(id, nombre);
        this.temperatura = temperaturaInicial;
    }

    @Override
    public void encender() {
        encendido = true;
        System.out.println(nombreDev + "Encendido, Temperatura: " + temperatura + "°C");
    }

    @Override
    public void apagar() {
        encendido = false;
        System.out.println(nombreDev + " apagado");
    }

    @Override
    public void mostrarEstado() {
        System.out.println("SmartThermostat " + nombreDev + " Estado: " + (encendido ? "Encendido" : "Apagado"));
    }

    public void ajustarTemperatura(double nuevaTemp) {

    if (nuevaTemp < 15 || nuevaTemp > 30) {
        System.out.println("Temperatura fuera de rango");
        return;
    }

    this.temperatura = nuevaTemp;
    System.out.println("Temp ajustada a " + nuevaTemp + "°C");
}


//con
}
