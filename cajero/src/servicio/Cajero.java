package servicio;

import modelo.CuentaBancaria;
//el proceso de las operaciones (๑ᵔ⤙ᵔ๑)
public class Cajero {
    
public void extraer(CuentaBancaria cuenta, double monto) {
    if (cuenta.isActiva()) {
        if (cuenta.getSaldo() >= monto && monto <= 10000) { //validacion de dato
            cuenta.setSaldo(cuenta.getSaldo() - monto); //actualiza
            cuenta.agregarHistorial("Extracción: " + monto); //registra
            System.out.println("Extracción exitosa. Nuevo saldo: " + cuenta.getSaldo());
        } else {
            System.out.println("Fondos insuficientes para realizar la extracción. O liomite de extraccion superado");
        }
    } else {
        System.out.println("La cuenta no está activa. No se puede realizar la extracción.");
    }
    String log = util.logger.genLog("Extracción", monto, cuenta.getSaldo());
    cuenta.agregarHistorial(log);
}
public void depositar(CuentaBancaria cuenta, double monto) {
    if (cuenta.isActiva()) {
        if (monto > 0){ //validacion de monto
        cuenta.setSaldo(cuenta.getSaldo() + monto);
        cuenta.agregarHistorial("Depósito: " + monto);
        System.out.println("Depósito exitoso. Nuevo saldo: " + cuenta.getSaldo());
        } else {
            System.out.print("monto debe ser mayor a 0");
        }
    } else {
        System.out.println("La cuenta no está activa. No se puede realizar el depósito.");
    }
    String log = util.logger.genLog("Depósito", monto, cuenta.getSaldo());
    cuenta.agregarHistorial(log);

}
public void consultarSaldo(CuentaBancaria cuenta) {
    if (cuenta.isActiva()) {
        System.out.println("Saldo actual: " + cuenta.getSaldo());
    } else {
        System.out.println("La cuenta no está activa. No se puede consultar el saldo.");
    }

}
public void transferir(CuentaBancaria cuentaOrigen, CuentaBancaria cuentaDestino, double monto) {
    if (cuentaOrigen.isActiva() && cuentaDestino.isActiva()) {
        if (cuentaOrigen.getSaldo() >= monto) {
            cuentaOrigen.setSaldo(cuentaOrigen.getSaldo() - monto);
            cuentaDestino.setSaldo(cuentaDestino.getSaldo() + monto);
            cuentaOrigen.agregarHistorial("Transferencia a " + cuentaDestino.getNumeroCuenta() + ": " + monto);
            cuentaDestino.agregarHistorial("Transferencia de " + cuentaOrigen.getNumeroCuenta() + ": " + monto);
            System.out.println("\nTransferencia exitosa. Nuevo saldo en cuenta origen: " + cuentaOrigen.getSaldo());
        
        } else {
            System.out.println("Fondos insuficientes para realizar la transferencia.");
        }
    } else {
        System.out.println("Una o ambas cuentas no están activas. No se puede realizar la transferencia.");
    } 
    String log = util.logger.genLog("Transferencia", monto, cuentaOrigen.getSaldo());
    cuentaOrigen.agregarHistorial(log);
}
public void mostrarHistorial(CuentaBancaria cuenta) {
    if (cuenta.isActiva()) {
        System.out.println("Historial de transacciones:"); 
        int inicio = Math.max(0, cuenta.getHistorial().size() - 10); // la resta dara el lugar de donde empezar apra mostrar las ultimas 10. con el 0 nos asegura a que si hay menos de 10, empiece desde el principio y el codigo no se rompa.

        for (int i= inicio; i < cuenta.getHistorial().size(); i++) {
            System.out.println("- " + cuenta.getHistorial().get(i));

        }
    } else{
        System.out.print("Cuenta no activa");
    }
}
}
