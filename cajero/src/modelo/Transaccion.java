package modelo;

import java.time.LocalDateTime; 
//info de la transaccion 𐔌՞. .՞𐦯
public class Transaccion {
    private TipoTrans tipo;
    private double monto;
    private LocalDateTime fecha;
    private String descripcion; 

   
    public Transaccion(TipoTrans tipo, double monto, LocalDateTime fecha, String descripcion) {
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = fecha;
        this.descripcion = descripcion;
    }

    public TipoTrans getTipo() {
        return tipo;
    }
    public double getMonto(){
        return monto;
    }
    public LocalDateTime getFecha(){
        return fecha;
    }
    public String getDescripcion(){
        return descripcion;
    }
}
