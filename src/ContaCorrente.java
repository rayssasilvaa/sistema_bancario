public class ContaCorrente extends Conta {
    public double taxa = 5.0;

    public ContaCorrente(String titular, int numero) {
        super(titular, numero);
    }

    @Override
    public boolean sacar(double valor) {
        double valorComTaxa = valor + taxa;

        if (valorComTaxa <= saldo) {
            saldo -= valorComTaxa;
            return true;
        }
        return false;
    }
}
