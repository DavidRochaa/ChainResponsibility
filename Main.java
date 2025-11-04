public class Main {

    public static void main(String[] args) {
        // O programador de borda (Main) não sabe como a cadeia é construída.
        // Ele apenas pede o início da cadeia para a Factory.
        absHandler cadeiaDeAprovacao = ApprovalChainFactory.getChain();

        System.out.println("--- Testando a Cadeia de Responsabilidades ---");

        // Teste 1: Deve ser tratado pelo Comprador
        double valor1 = 500.00;
        System.out.println("\nTentando aprovar R$ " + valor1);
        cadeiaDeAprovacao.handleRequest(valor1);

        // Teste 2: Deve ser tratado pelo Gerente
        double valor2 = 25000.00;
        System.out.println("\nTentando aprovar R$ " + valor2);
        cadeiaDeAprovacao.handleRequest(valor2);

        // Teste 3: Deve ser tratado pelo Diretor
        double valor3 = 100000.00;
        System.out.println("\nTentando aprovar R$ " + valor3);
        cadeiaDeAprovacao.handleRequest(valor3);

        // Teste 4: Valor de borda (limite do comprador)
        double valor4 = 1000.00;
        System.out.println("\nTentando aprovar R$ " + valor4);
        cadeiaDeAprovacao.handleRequest(valor4);
    }
}