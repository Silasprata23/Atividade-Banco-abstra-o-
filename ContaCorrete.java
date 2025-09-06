package Banco;

public class ContaCorrete extends Conta{

    public ContaCorrete(double saldo, String titular, int agencia, int numero) {
        super(saldo, titular, agencia, numero);
    }

    @Override
    void calculartarifamensal() {
        System.out.println("A taxa mensa é R$:12,00");
        saldo = saldo - 12;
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
