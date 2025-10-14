package PRIMERA_PARTE;

public class CuentaBancaria {

    private String numeroCuenta;
    private double saldo;


    public CuentaBancaria(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }


    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito de $" + monto + " realizado.");
    }

    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro de $" + monto + " realizado.");
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }

    public void consultarSaldo() {
        System.out.println("Saldo actual: $" + saldo);
    }
}

