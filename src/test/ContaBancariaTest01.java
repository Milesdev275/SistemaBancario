package test;

import dominio.ContaBancaria;

import java.util.Locale;

public class ContaBancariaTest01 {
    public static void main(String[] args) {
        Locale brasil = Locale.forLanguageTag("pt-BR");

        // Cadastro das duas contas.
        ContaBancaria conta01 = new ContaBancaria();
        conta01.setTitular("Rafael");
        conta01.setNumeroConta(1001);

        ContaBancaria conta02 = new ContaBancaria();
        conta02.setTitular("Ana");
        conta02.setNumeroConta(1002);

        // Operações válidas.
        conta01.depositar(1000);
        conta01.sacar(350);
        conta02.depositar(500);

        System.out.println("========== CONTA 01 ==========");
        conta01.exibirDados();

        System.out.println("\n========== CONTA 02 ==========");
        conta02.exibirDados();

        System.out.println("\n========== OPERAÇÕES INVÁLIDAS ==========");
        conta01.depositar(-100);
        conta01.sacar(5000);
        conta02.depositar(0);
        conta02.sacar(-50);

        System.out.printf(brasil, "Saldo de %s após os testes: R$ %.2f%n",
                conta01.getTitular(), conta01.getSaldo());
        System.out.printf(brasil, "Saldo de %s após os testes: R$ %.2f%n",
                conta02.getTitular(), conta02.getSaldo());

        // conta01.saldo = 999999; // Erro de compilação: saldo é private.

        System.out.println("\n========== TRANSFERÊNCIA DE R$ 150,00 ==========");
        conta01.transferir(conta02, 150);
        System.out.printf(brasil, "%s: R$ %.2f%n", conta01.getTitular(), conta01.getSaldo());
        System.out.printf(brasil, "%s: R$ %.2f%n", conta02.getTitular(), conta02.getSaldo());
    }
}
