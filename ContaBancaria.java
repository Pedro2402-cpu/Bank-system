public class ContaBancaria {

    String titular;
    double saldo;

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Valor depositado com sucesso!");
        } else {
            System.out.println("Valor inválido, não pode depositar!");
        }
    }

    public boolean sacar(double valor) {
        if (valor <= saldo && valor > 0) {
            saldo -= valor;
            System.out.println("Valor sacado com sucesso!");
            return true;
        } else {
            System.out.println("Você não pode sacar esse valor");
            return false;
        }
    }

    public void mostrarSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: R$ " + saldo);
    }
}
