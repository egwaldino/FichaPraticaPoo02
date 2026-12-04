package Ex01;

import static Ex01.TipoCombustivel.*;

public class Main {
    public static void main(String[] args) {
        Carro A = new Carro("BMW", "M5 Competition", "Preto", 2023, 625, 4395, GASOLINA, 11.1);
        Carro B = new Carro("Mercedez-Benz", "C63 AMG", "Cinzento", 2022, 249, 3982, DISEL, 8.9);
        Carro C = new Carro("Volkswagen", "Polo 1.4", "Branco", 1995, 60, 1390, GPL, 8.0);
        Carro D = new Carro("Pegeout", "106 1.1", "Vermelho", 1995, 60, 1124, DISEL, 6.5);

        A.ligar();
        System.out.println("\n******************************\n");
        B.ligar();
        System.out.println("\n******************************\n");
        C.ligar();
        System.out.println("\n******************************\n");
        D.ligar();

        System.out.println("\n**************+++++++++++++++*\n");
        A.corrida(B);
        System.out.println("\n***********+++++++++++++++****\n");
        C.corrida(D);


        Carro carroVencedor1 = A.corrida(B);

        Carro carroVencedor2 = C.corrida(D);


    }
}

