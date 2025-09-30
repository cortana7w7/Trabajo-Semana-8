package org.example;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CuentaBancaria cuenta = new CuentaBancaria(1000);
        Thread cajero1 = new Thread(new Cajero(cuenta, "Cajero 1", 500));
        Thread cajero2 = new Thread(new Cajero(cuenta, "Cajero 2", 500));
        Thread cajero3 = new Thread(new Cajero(cuenta, "Cajero 3", 500));

        cajero1.start();
        cajero2.start();
        cajero3.start();


        cajero1.join();
        cajero2.join();
        cajero3.join();


        System.out.println("\nSaldo final de la cuenta: " + cuenta.getSaldo());
    }
}
