package Banco;

public class ContaPoupanca extends Conta{

    public ContaPoupanca(double saldo, String titular, int agencia, int numero) {
        super(saldo, titular, agencia, numero);
    }

    @Override
    void calculartarifamensal() {
        System.out.println("Não tem taxa mensal ");
    }

    @Override
    public void depositar(double valor) {
        super.depositar(valor);
    }

    @Override
    public void sacar(double valor) {
        super.sacar(valor);
    }

    @Override
    public void exibirsaldo() {
        super.exibirsaldo();
    }
}
