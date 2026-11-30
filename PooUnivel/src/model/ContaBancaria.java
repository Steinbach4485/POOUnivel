
package model;

public class ContaBancaria {

    private int numeroConta;
    private String titular;
    private double saldo;

    public ContaBancaria(int numeroConta, String titular, double saldo) {
        if (numeroConta <= 0) {
            throw new IllegalArgumentException("Número da conta inválido!");
        }

        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular inválido!");
        }

        if (saldo < 0) {
            throw new IllegalArgumentException("Saldo inválido!");
        }

        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor do depósito inválido!");
        }

        saldo += valor;
        System.out.println("Depósito realizado com sucesso!");
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor do saque inválido!");
        }

        if (valor > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente!");
        }

        saldo -= valor;
        System.out.println("Saque realizado com sucesso!");
    }

    public void apresentarDados() {
        System.out.println("\n--- DADOS DA CONTA ---");
        System.out.println("Número: " + numeroConta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: R$ " + saldo);
    }
}
