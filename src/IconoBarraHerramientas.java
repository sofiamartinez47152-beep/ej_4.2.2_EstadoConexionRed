public class IconoBarraHerramientas implements ObservadorRed{
    @Override
    public void actualizar(EstadoRed nuevoEstado){
        //Reacciona cambiando el color o tipo de icono según el estado recibido
        if(nuevoEstado == EstadoRed.CONECTADO){
            System.out.println("Icono Barra de Herramientas: [VERDE - Señal completa]");
        }else if(nuevoEstado == EstadoRed.INTERMITENTE){
            System.out.println("Icono Barra de Herramientas: [AMARILLO - Señal inestable]");
        }else{
            System.out.println("Icono Barra de Herramientas: [ROJO - Sin señal]");
        }
    }
}