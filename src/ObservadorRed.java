//Interfaz común para que los componentes visuales reciban los cambios sin consultar al monitor
public interface ObservadorRed{
    void actualizar(EstadoRed nuevoEstado);
}