package excepcion;

public class SaldoInsuficiente extends Exception { //saldo < monto solicitado
    public SaldoInsuficiente(String mensaje) {
        super(mensaje);
    }
    
}
