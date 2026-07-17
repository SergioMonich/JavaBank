public class Conta {

    private double saldo = 0.00;

    //métodos para consultar saldo da conta
    public void saldo() {
        System.out.printf("SALDO: R$ %.2f%n", saldo);
    }

    //métodos para depositar valores da conta
    public void depositar(double valorDeposito) {

        if (valorDeposito <= 0) {
            System.out.println("VALOR INVÁLIDO! O DEPÓSITO DEVE SER MAIOR QUE ZERO.");
            return;
        }
        saldo += valorDeposito;
        System.out.printf("DEPÓSITO REALIZADO COM SUCESSO! SALDO ATUALIZADO: R$ %.2f%n", saldo);

    }

    //métodos para sacar valores da conta
    public void sacar(double valorSaque) {
        
        if (valorSaque <= 0) {
            System.out.println("VALOR INVÁLIDO! O SAQUE DEVE SER MAIOR QUE ZERO.");
            return;
        }
        if (valorSaque > saldo) {
            System.out.println("SALDO INSUFICIENTE! O SAQUE NÃO PODE SER MAIOR QUE O SALDO DISPONÍVEL.");
            return;
        }
        saldo -= valorSaque;
        System.out.printf("SAQUE REALIZADO COM SUCESSO! SALDO ATUALIZADO: R$ %.2f%n", saldo);

    }

}
