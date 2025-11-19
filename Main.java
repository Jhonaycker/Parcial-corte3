public class Main {
    public static void main(String[] args) {

        ControladorCentral controlador = new ControladorCentral();

        SmartLight luz1 = new SmartLight(1, "Luz en la sala", 80);
        SmartThermostat temp1 = new SmartThermostat(2, "Termostato", 22.5);
        SmartCamera cam1 = new SmartCamera(3, "Cámara de seguridad", "1080p");

        controlador.agregarDispositivo(luz1);
        controlador.agregarDispositivo(temp1);
        controlador.agregarDispositivo(cam1);

        controlador.listarDispositivos();

        controlador.encenderTodos();
        controlador.mostrarEstados();

        controlador.apagarTodos();
        controlador.mostrarEstados();
    }

    //archivos
}
