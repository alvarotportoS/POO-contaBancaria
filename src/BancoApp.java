public class BancoApp {
    public static void main(String[] args) {

        // Criando duas contas bancárias
        ContaBancaria conta1 = new ContaBancaria("Alvaro", 9292;
        ContaBancaria conta2 = new ContaBancaria("Otavio", 6969);

        // Operações conta 1
        System.out.println("Operações na Conta 1:");
        conta1.deposito(500);
        conta1.exibirInformacoes();

        conta1.saque(200);
        conta1.exibirInformacoes();

        // Operações conta 2
        System.out.println("Operações na Conta 2:");
        conta2.deposito(1000);
        conta2.exibirInformacoes();

        conta2.saque(1500);  // saque maior que o saldo
        conta2.exibirInformacoes();

        conta2.saque(300);
        conta2.exibirInformacoes();
    }
}