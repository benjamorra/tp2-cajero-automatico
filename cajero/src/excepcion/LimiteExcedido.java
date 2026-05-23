package excepcion;

public class LimiteExcedido extends Exception { //monto > $10,000 por operación 
    public LimiteExcedido(String mensaje) {
        super(mensaje);
    }   
}
