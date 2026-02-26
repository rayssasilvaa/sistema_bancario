public abstract class Conta {
    protected String titular;
    protected int numero;
    protected double saldo;

    public Conta(String titular, int numero){
        this.titular = titular;
        this.numero = numero;
        this.saldo = 0.0;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public final void depositar(double valor){
        saldo += valor;
    }

    public abstract boolean sacar(double valor);

    public void exibirDados(){
        System.out.println("Titular: " + this.titular);
        System.out.println("Número: " + this.numero);
        System.out.printf("Saldo: R$: %.2f\n", saldo);
    }

}
