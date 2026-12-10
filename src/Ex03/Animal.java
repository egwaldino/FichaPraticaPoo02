package Ex03;

public class Animal {
    private String nome;
    private String especie;
    private String paisOrigem;
    private double peso;
    private String[] alimento;
    private ReinoAnimal reino;

    public Animal(String nome, String especie, String paisOrigem, double peso, String[] alimento, ReinoAnimal reino) {
        this.nome = nome;
        this.especie = especie;
        this.paisOrigem = paisOrigem;
        this.peso = peso;
        this.alimento = alimento;
        this.reino = reino;
    }

    public void fazerBarulho() {
        switch (this.reino) {
            case MAMIFERO:
                System.out.println("Tinoninoni");
                break;

            case ANFIBIO:
                System.out.println("Brrrrrr");
                break;

            case AVE:
                System.out.println("Kwak Kwak");
                break;

            case PEIXE:
                System.out.println("Blub Blub Splash");
                break;

            case REPTIL:
                System.out.println("Pssssss");
                break;
        }
    }

    public void comer(String alimento, double pesoAlimento) {
        boolean gostaComida = false;

        for (int i = 0; i < this.alimento.length; i++) {
            if (this.alimento[i].equalsIgnoreCase(alimento)) {
                gostaComida = true;
            }
        }
        if (gostaComida) {
            System.out.println("Comendo... yummy.. yummy..\n");
            this.peso += pesoAlimento / 1000;

            this.fazerBarulho();
            System.out.println("O " + this.nome + "  " + this.especie + " comeu " + alimento + " e ganhou mais " + pesoAlimento + "Kg");
            System.out.println("Peso final " + this.peso);
        } else {
            System.out.println("Recusou...\n");
            System.out.println("O " + this.nome + "  " + this.especie + " não comeu " + alimento);
        }
    }
}
