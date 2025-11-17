public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public ContaBancaria(String titular, int numeroConta) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    //metodos obrigatorios
    public void deposito(double valor) {
        if (valor <= 0) {
            System.out.println("Valor indisponivel");
        } else {
            System.out.println(valor + "foi depositado na sua conta");
            saldo = saldo + valor;
        }
        public void saque ( double valor){
            if (valor <= saldo) {
                saldo = saldo - valor;
                System.out.println("Saque realizado");
            } else {
                System.out.println(valor + "foi depositado na sua conta");
            }
        }
        public void exibirInformacoes () {
            System.out.println("Titular" + this.titular);
            System.out.println("Número da conta" + this.numeroConta);
            System.out.println("Saldo:" + this.saldo);
            System.out.println("=================");
        }
    }
}
