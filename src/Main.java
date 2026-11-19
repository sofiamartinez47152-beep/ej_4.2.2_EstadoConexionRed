public class Main {
    public static void main(String[] args){
        MonitorRed monitor = new MonitorRed();
        //Creo los componentes visuales
        ObservadorRed icono = new IconoBarraHerramientas();
        ObservadorRed mensaje = new MensajeBarraEstado();
        //Los suscribo al monitor de red
        monitor.suscribir(icono);
        monitor.suscribir(mensaje);
        //Simulo cambios en la red: ambos componentes se actualizan solos
        monitor.cambiarEstado(EstadoRed.INTERMITENTE);
        monitor.cambiarEstado(EstadoRed.DESCONECTADO);
        //Si vuelvo a pasar el mismo estado, no notifica de nuevo
        monitor.cambiarEstado(EstadoRed.DESCONECTADO);
        //Vuelve la conexión
        monitor.cambiarEstado(EstadoRed.CONECTADO);
    }
}