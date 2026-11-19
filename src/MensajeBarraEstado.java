public class MensajeBarraEstado implements ObservadorRed{
    @Override
    public void actualizar(EstadoRed nuevoEstado){
        //Actualiza el texto informativo en la barra inferior
        if(nuevoEstado == EstadoRed.CONECTADO){
            System.out.println("Barra de Estado: Conexión a internet activa.");
        }else if(nuevoEstado == EstadoRed.INTERMITENTE){
            System.out.println("Barra de Estado: Atención, la conexión es intermitente.");
        }else{
            System.out.println("Barra de Estado: Sin conexión a la red local.");
        }
    }
}