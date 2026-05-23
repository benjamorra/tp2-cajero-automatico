package modelo; //aca se guarda datos d la cuenta 𐔌՞. .՞𐦯

import java.util.ArrayList;

public class CuentaBancaria {
    private String NumeroCuenta;
    private String titular;
    private double saldo;
    private boolean activa;
    private ArrayList<String> historial;

    public CuentaBancaria(String NumeroCuenta, String titular, double saldo) {
        this.NumeroCuenta = NumeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
        this.activa = true; // Por defecto, la cuenta está activa al crearla
        this.historial = new ArrayList<>();
    }

    // Getters y setters
    public String getNumeroCuenta() {
        return NumeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean isActiva() {
        return activa;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public void agregarHistorial(String transaccion) {
        historial.add(transaccion);
    }
    public ArrayList<String> getHistorial() {
        return historial;
    }
}

