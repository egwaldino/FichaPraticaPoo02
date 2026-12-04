package Ex02;

public class ContaBancaria {
    private String iban;
    private String titular;
    private double saldo = 0;

    private int anoAbertura = 2025;
    private double margemEmprestimo = 0.5;
    private double valorDivida = 0;


    public ContaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
    }

    public void depositar(double valor) {
        this.saldo += valor;
        System.out.println(valor + "€ depositados na conta " + this.iban);
        System.out.println("Saldo atual: " + saldo);
    }

    public void levantar(double valor) {
        if (this.saldo > valor) {
            this.saldo -= valor;
            System.out.println(valor + "€ levantados da conta " + this.iban);
            System.out.println("Saldo atual: " + saldo);
        } else {
            System.out.println("Saldo insuficiente na conta " + this.iban + ". Levantamento de " + valor + "€ foi recusado");
            System.out.println("Saldo atual: " + saldo);
        }
    }

    public void transferenccia(double valor, ContaBancaria contaDestino) {
        if (this.saldo >= valor) {

            this.saldo -= valor;
            contaDestino.saldo += valor;

            System.out.println(valor + "€ transferidos da conta " + this.iban + " para a conta " + contaDestino.iban);
            System.out.println("Saldo atual: " + saldo);
        } else {
            System.out.println("Saldo insuficiente na conta " + this.iban + ". Transferência de " + valor + " para a conta " + contaDestino.iban + " foi recusado.");
            System.out.println("Saldo atual: " + saldo);
        }
    }

    public void pedirEmprestimo(double valor) {

        double emprestimo = this.saldo * margemEmprestimo;

        if(emprestimo >= valor) {
            System.out.println("Emprestado");
        } else {
            System.out.println("Não emprestado");
        }
    }
}
