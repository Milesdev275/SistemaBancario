# Sistema Bancário em Java

Exercício do segundo semestre de Análise e Desenvolvimento de Sistemas (ADS) sobre orientação a objetos, encapsulamento e regras de negócio. O programa demonstra no console o cadastro e as operações de duas contas bancárias.

## Estrutura do projeto

- [`ContaBancaria`](src/dominio/ContaBancaria.java) guarda os dados da conta e implementa cadastro, consulta, depósito, saque e transferência.
- [`ContaBancariaTest01`](src/test/ContaBancariaTest01.java) contém o método `main` que executa o exemplo com as contas de Rafael e Ana.

## Como executar no IntelliJ IDEA

1. Abra a pasta `SistemaBancario` em **File > Open**.
2. Confira se o **Project SDK** está configurado com o JDK 25 em **File > Project Structure**.
3. Abra `src/test/ContaBancariaTest01.java` e clique no botão verde ao lado do método `main`.
4. Confira o resultado na janela **Run**.

## Regras de negócio

- O titular deve ter um nome preenchido e o número da conta deve ser maior que zero.
- Depósitos e saques exigem valores positivos e finitos. O saque também exige saldo suficiente.
- A transferência exige uma conta de destino, um valor positivo e finito e saldo suficiente na origem. Antes do débito, a classe verifica se o saldo do destino continuará finito.

## Resultado do exemplo

| Etapa | Rafael (1001) | Ana (1002) |
| --- | ---: | ---: |
| Após as operações válidas | R$ 650,00 | R$ 500,00 |
| Após as quatro tentativas inválidas | R$ 650,00 | R$ 500,00 |
| Após Rafael transferir R$ 150,00 para Ana | R$ 500,00 | R$ 650,00 |

As tentativas inválidas do exemplo são um depósito de −R$ 100,00 e um saque de R$ 5.000,00 na conta de Rafael, além de um depósito de R$ 0,00 e um saque de −R$ 50,00 na conta de Ana.

## Encapsulamento do saldo

O atributo `saldo` é `private`, então tentar atribuir um valor com `conta01.saldo = 999999` em outra classe causa um erro de compilação. `getSaldo()` permite consultar o valor. Como a classe não oferece `setSaldo()`, toda alteração passa pelos métodos que validam as operações bancárias.
