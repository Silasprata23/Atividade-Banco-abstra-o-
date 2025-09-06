package Banco;

public class ContaJuritica extends Conta{

    public ContaJuritica(double saldo, String titular, int agencia, int numero) {
        super(saldo, titular, agencia, numero);
    }

    @Override
    void calculartarifamensal() {
       saldo = (saldo - 20);

       System.out.println("A taxa é R$:20,00");
    }

    @Override
    public void sacar(double valor) {
        super.sacar(valor);

        saldo = (saldo - valor) - 1.5;
    }

    @Override
    public void exibirsaldo() {
        super.exibirsaldo();
    }

    @Override
    public void depositar(double valor) {
        super.depositar(valor);
    }
}
