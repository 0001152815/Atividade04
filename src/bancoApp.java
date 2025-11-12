// Arquivo: BancoApp.java

public class bancoApp {

    public static void main(String[] args) {

        System.out.println("=== BEM-VINDO AO BANCO APP ===");

        // --- 5. Programa Principal ---

        // Regra: "Crie duas contas bancárias diferentes"
        contaBancaria conta1 = new contaBancaria("Maria Souza", 1001);
        contaBancaria conta2 = new contaBancaria("Joao Pereira", 1002);

        // --- Operações na Conta 1 (Maria Souza) ---
        System.out.println("\n*** Operações na Conta de " + conta1.getTitular() + " ***");

        // Regra: "Exiba as informações das contas após cada operação."
        conta1.exibirInformacoes(); // Estado inicial (Saldo R$ 0,00)

        // Operação de depósito
        conta1.depositar(1500.75);
        conta1.exibirInformacoes(); // Saldo R$ 1500,75

        // Operação de saque
        conta1.sacar(300.25);
        conta1.exibirInformacoes(); // Saldo R$ 1200,50

        // Teste de saque com valor maior que o saldo
        conta1.sacar(2000.00); // Deve falhar (Saldo insuficiente)
        conta1.exibirInformacoes(); // Saldo deve permanecer R$ 1200,50

        // Teste de depósito com valor inválido
        conta1.depositar(-100.00); // Deve falhar (Valor inválido)
        conta1.exibirInformacoes(); // Saldo deve permanecer R$ 1200,50

        // --- Operações na Conta 2 (Joao Pereira) ---
        System.out.println("\n*** Operações na Conta de " + conta2.getTitular() + " ***");

        conta2.exibirInformacoes(); // Estado inicial (Saldo R$ 0,00)

        // Operação de depósito
        conta2.depositar(500.00);
        conta2.exibirInformacoes(); // Saldo R$ 500,00

        // Operação de saque
        conta2.sacar(499.00);
        conta2.exibirInformacoes(); // Saldo R$ 1,00

        // Teste de saque deixando saldo negativo (deve falhar)
        conta2.sacar(1.01); // Deve falhar (Saldo insuficiente)
        conta2.exibirInformacoes(); // Saldo deve permanecer R$ 1,00

        System.out.println("=== FIM DAS OPERAÇÕES ===");
    }
}