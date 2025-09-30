package org.example;

public class Cajero implements Runnable {
    private CuentaBancaria cuenta;
    private String nombre;
    private double montoRetiro;

    public Cajero(CuentaBancaria cuenta, String nombre, double montoRetiro) {
        this.cuenta = cuenta;
        this.nombre = nombre;
        this.montoRetiro = montoRetiro;
    }

    @Override
    public void run() {
        try {
            System.out.println(nombre + " intentando retirar: " + montoRetiro);
            cuenta.retirar(montoRetiro);
            System.out.println(nombre + " completó el retiro exitosamente");
        } catch (SaldoInsuficienteException e) {
            System.out.println(nombre + ": " + e.getMessage());
        }
    }
}
