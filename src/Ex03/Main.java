package Ex03;

public class Main {
    public static void main(String[] args) {
        Animal zebra = new Animal(
                "Poolie",
                "Riscada",
                "África do Sul",
                450,
                new String[]{"Erva", "Folhas", "Frutos"},
                ReinoAnimal.MAMIFERO
        );

        Animal leao = new Animal(
                "Simba",
                "Dourado",
                "Quénia",
                190,
                new String[]{"Carne", "Antílopes", "Zebras"},
                ReinoAnimal.MAMIFERO
        );

        Animal elefante = new Animal(
                "Dumbo",
                "Cinzento",
                "Angola",
                5000,
                new String[]{"Erva", "Casca de árvores", "Frutos"},
                ReinoAnimal.MAMIFERO
        );

        Animal girafa = new Animal(
                "Melman",
                "Amarelada com manchas castanhas",
                "Tanzânia",
                1200,
                new String[]{"Folhas", "Acácias"},
                ReinoAnimal.MAMIFERO
        );

        Animal pinguim = new Animal(
                "Pingu",
                "Preto e branco",
                "Antártida",
                30,
                new String[]{"Peixes", "Lulas", "Krill"},
                ReinoAnimal.AVE
        );

        System.out.println("***************** BARULHO ANIMAL *****************");
        zebra.fazerBarulho();

        System.out.println("\n***************** ALIMENTAR ANIMAL *****************");
        zebra.comer("Carne", 1000);
        System.out.println();
        zebra.comer("Erva", 1000);
    }
}
