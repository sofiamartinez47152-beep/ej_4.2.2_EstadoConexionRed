import java.util.ArrayList;
import java.util.List;

public class MonitorRed{
    private EstadoRed estadoActual;
    //Lista privada para que nadie de afuera pueda modificar los suscriptores directamente
    private List<ObservadorRed> suscriptores;
    public MonitorRed(){
        this.estadoActual = EstadoRed.CONECTADO;
        this.suscriptores = new ArrayList<>();
    }
    public void suscribir(ObservadorRed suscriptor){
        //Evito nulos y duplicados
        if(suscriptor != null && !suscriptores.contains(suscriptor)){
            suscriptores.add(suscriptor);
        }
    }
    public void desuscribir(ObservadorRed suscriptor){
        suscriptores.remove(suscriptor);
    }
    //Recorro una copia de la lista para notificar de forma segura
    private void notificar(){
        for(ObservadorRed suscriptor : new ArrayList<>(suscriptores)){
            suscriptor.actualizar(estadoActual);
        }
    }
    //Cambia el estado de la red y avisa solo si realmente hubo un cambio
    public void cambiarEstado(EstadoRed nuevoEstado){
        if(nuevoEstado == null || this.estadoActual == nuevoEstado){
            return;
        }
        this.estadoActual = nuevoEstado;
        System.out.println("\n[MonitorRed] El estado de la red cambió a: " +estadoActual);
        notificar();
    }
}