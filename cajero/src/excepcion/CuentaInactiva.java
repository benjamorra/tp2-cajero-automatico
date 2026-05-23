package excepcion;

public class CuentaInactiva extends Exception {
    public CuentaInactiva(String mensaje) {
        super(mensaje);
    }
}
