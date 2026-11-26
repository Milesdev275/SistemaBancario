package dominio;

import java.util.Locale;

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public void setTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            System.out.println("Erro no cadastro: informe o nome do titular.");
            return;
        }

        this.titular = titular;
    }

    public void setNumeroConta(int numeroConta) {
        if (numeroConta <= 0) {
            System.out.println("Erro no cadastro: o número da conta deve ser maior que zero.");
            return;
        }

        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return this.titular;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0 || !Double.isFinite(valor)) {
            System.out.println("Depósito recusado: informe um valor positivo e finito.");
            return;
        }

        if (!Double.isFinite(this.saldo + valor)) {
            System.out.println("Depósito recusado: o saldo ultrapassaria o limite permitido.");
            return;
        }

        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0 || !Double.isFinite(valor)) {
            System.out.println("Saque recusado: informe um valor positivo e finito.");
            return;
        }

        if (valor > this.saldo) {
            System.out.println("Saque recusado: saldo insuficiente.");
            return;
        }

        this.saldo -= valor;
    }

    public void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.printf(Locale.forLanguageTag("pt-BR"), "Saldo: R$ %.2f%n", this.saldo);
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            System.out.println("Transferência recusada: informe a conta de destino.");
            return;
        }

        if (valor <= 0 || !Double.isFinite(valor)) {
            System.out.println("Transferência recusada: informe um valor positivo e finito.");
            return;
        }

        if (valor > this.saldo) {
            System.out.println("Transferência recusada: saldo insuficiente.");
            return;
        }

        if (destino == this) {
            return;
        }

        // Confira o saldo do destino antes de retirar o dinheiro da origem.
        if (!Double.isFinite(destino.getSaldo() + valor)) {
            System.out.println("Transferência recusada: o saldo do destino ultrapassaria o limite permitido.");
            return;
        }

        this.sacar(valor);
        destino.depositar(valor);
    }
}
