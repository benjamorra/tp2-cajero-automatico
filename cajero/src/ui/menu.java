package ui;

import java.util.Scanner;

import modelo.CuentaBancaria;
import servicio.Cajero;

public class menu {

    Scanner teclado= new Scanner(System.in);
    Cajero cajero = new Cajero();

    public void MostrarMenu (){
        int n;
        CuentaBancaria cuenta = null;
        CuentaBancaria cuenta0= new CuentaBancaria("5151", "OldestDream", 51);
        CuentaBancaria cuenta1= new CuentaBancaria("4951", "Dokja", 100000);
        CuentaBancaria cuenta2= new CuentaBancaria("333", "Jonghyeok", 238401);
        CuentaBancaria cuenta3= new CuentaBancaria("1863", "SPlotter", 999999);
        //se usa do while para que se ejecute una vez al menos pq es un menu

        
        System.out.println("ingrese cuenta:");
        String numeroCuenta = teclado.next();
        if (numeroCuenta.equals(cuenta0.getNumeroCuenta())) {
            cuenta = cuenta0;
        } else if (numeroCuenta.equals(cuenta1.getNumeroCuenta())) {
            cuenta = cuenta1;
        } else if (numeroCuenta.equals(cuenta2.getNumeroCuenta())) {
            cuenta = cuenta2;
        } else if (numeroCuenta.equals(cuenta3.getNumeroCuenta())) {
            cuenta = cuenta3;
        } else {
            System.out.println("Cuenta no encontrada. Saliendo...");
            return; 
        }
        
        do {
            System.out.print("Cajero _________________ \n");
            System.out.println("1. Depositar");
            System.out.println("2. Extraer");
            System.out.println("3. Transferir");
            System.out.println("4. Consultar Saldo");
            System.out.println("5. Historial");
            System.out.println("0. Salir");
            System.out.print("opcion: ");
            n = teclado.nextInt();

            switch (n) {
                case 1:
                    System.out.println("Ingrese el monto a depositar: ");
                    double monto = teclado.nextDouble();
                    cajero.depositar(cuenta, monto);
                    break;
                case 2:
                    System.out.println("Ingrese el monto a extraer: ");
                    double montoExtraer = teclado.nextDouble();
                    cajero.extraer(cuenta, montoExtraer);
                    break;
                case 3:
                    System.out.println("\nCuentas existentes:");
                    System.out.println("Cuenta0:" + cuenta0.getNumeroCuenta() + " titular: " + cuenta0.getTitular());
                    System.out.println("Cuenta1:" + cuenta1.getNumeroCuenta() + " titular: " + cuenta1.getTitular());
                    System.out.println("Cuenta2:" + cuenta2.getNumeroCuenta() + " titular: " + cuenta2.getTitular());
                    System.out.println("Cuenta3:" + cuenta3.getNumeroCuenta() + " titular: " + cuenta3.getTitular());
                    System.out.println("Ingrese cuenta destino: ");
                    String Destino = teclado.next();
                    CuentaBancaria CuentaDestino = null;
                    
                    System.out.println("Destino:" + Destino);

                    System.out.println("Ingrese el monto a transferir: ");
                    double montoTransferir = teclado.nextDouble();

                    //pq if nunca se cumplia, se imprime para corroborar:

                    if (Destino.equals(cuenta1.getNumeroCuenta())) {
                        CuentaDestino = cuenta1;
                    } else if (Destino.equals(cuenta2.getNumeroCuenta())) {
                        CuentaDestino = cuenta2;
                    } else if (Destino.equals(cuenta3.getNumeroCuenta())) {
                        CuentaDestino = cuenta3;
                    } else if (Destino.equals(cuenta0.getNumeroCuenta())) {
                        CuentaDestino = cuenta0;
                    } 
                    
                    if (CuentaDestino != null) {
                        cajero.transferir(cuenta, CuentaDestino, montoTransferir);
                    } else {
                        System.out.println("Cuenta destino no encontrada.");
                    }

                    break;
                case 4:
                    
                    cajero.consultarSaldo(cuenta);
                    break;
                case 5:
                    cajero.mostrarHistorial(cuenta);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }

        }while (n!= 0);

    }

}
