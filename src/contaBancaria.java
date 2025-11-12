// Arquivo: ContaBancaria.java

public class contaBancaria {

    // --- 1. Atributos Obrigatórios ---
    // Todos os atributos são privados, seguindo o princípio do encapsulamento.
    private String titular;
    private int numeroConta;
    private double saldo;

    // --- 2. Construtor ---
    // Recebe titular e número da conta. Saldo inicia com 0.
    public contaBancaria(String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0; // Saldo deve iniciar com 0
    }

    // --- 3. Getters e Setters ---

    // Getter para titular
    public String getTitular() {
        return titular;
    }

    // Setter para titular
    public void setTitular(String titular) {
        this.titular = titular;
    }

    // Getter para numeroConta
    public int getNumeroConta() {
        return numeroConta;
    }

    // Setter para numeroConta (embora geralmente números de conta não mudem,
    // o exercício pede getters e setters, então incluímos)
    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    // Getter para saldo
    public double getSaldo() {
        return saldo;
    }

    // NÃO HÁ setSaldo(), conforme a regra:
    // "O saldo não pode ser alterado diretamente"

    // --- 4. Métodos Obrigatórios ---

    /**
     * Aumenta o saldo da conta.
     * Não aceita valores negativos ou iguais a zero.
     *
     * @param valor Valor a ser depositado (deve ser > 0)
     */
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
        } else {
            // Regra: "Não deve aceitar valores negativos ou iguais a zero."
            System.out.println("Erro: Valor de depósito inválido. O valor deve ser maior que zero.");
        }
    }

    /**
     * Diminui o saldo da conta.
     * Não permite que o saldo fique negativo.
     *
     * @param valor Valor a ser sacado (deve ser > 0)
     */
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: Valor de saque inválido. O valor deve ser maior que zero.");
        } else if (valor > this.saldo) {
            // Regra: "Caso o valor do saque seja maior que o saldo, deve exibir uma mensagem"
            System.out.println("Saldo insuficiente para realizar o saque de R$ " + String.format("%.2f", valor) + ".");
        } else {
            // Regra: "Não deve permitir que o saldo fique negativo." (esta condição já garante isso)
            this.saldo -= valor;
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
        }
    }

    /**
     * Mostra o nome do titular, o número da conta e o saldo atual formatado.
     */
    public void exibirInformacoes() {
        System.out.println("\n--- Informações da Conta ---");
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da Conta: " + this.numeroConta);
        // Usando String.format para formatar o saldo com 2 casas decimais
        System.out.println("Saldo Atual: R$ " + String.format("%.2f", this.saldo));
        System.out.println("------------------------------\n");
    }
}