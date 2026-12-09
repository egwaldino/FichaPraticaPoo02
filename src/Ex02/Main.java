package Ex02;

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaBancaria1 = new ContaBancaria("12345", "Robson");
        ContaBancaria contaBancaria2 = new ContaBancaria("67890", "Rafael");
        ContaBancaria contaBancaria3 = new ContaBancaria("54321", "Carlos");
        ContaBancaria contaBancaria4 = new ContaBancaria("11223", "Egwaldino");

        System.out.println("*************** DEPOSITOS ***************");
        contaBancaria1.depositar(100);

        System.out.println("\n****************************************");
        contaBancaria2.depositar(150);

        System.out.println("\n****************************************");
        contaBancaria3.depositar(200);

        System.out.println("\n****************************************");
        contaBancaria1.pedirEmprestimo(50);
        contaBancaria2.pedirEmprestimo(75);
        contaBancaria3.pedirEmprestimo(100);

        System.out.println("\n****************************************");
        contaBancaria1.pedirEmprestimo(100);

        System.out.println("\n****************************************");
        contaBancaria1.amortizarEmprestimo(50);
        contaBancaria2.amortizarEmprestimo(75);
        contaBancaria3.amortizarEmprestimo(100);

        System.out.println("\n****************************************");
        contaBancaria4.depositar(100);
        contaBancaria4.levantar(25000);
    }
}
