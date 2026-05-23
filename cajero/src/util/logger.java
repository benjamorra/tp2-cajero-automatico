
package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class logger {
    public static String genLog(
        String tipo,
        double monto,
        double saldo
    ){
        LocalDateTime fechaHora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fecha = fechaHora.format(formato);
        String log = String.format("%s - %s: Monto: %.2f, Saldo: %.2f", fecha, tipo, monto, saldo);
        return log;

      


    }
}
