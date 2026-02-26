public class ContaPoupanca extends Conta {
    public ContaPoupanca(String titular, int numero) {
        super(titular, numero);
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }
}
