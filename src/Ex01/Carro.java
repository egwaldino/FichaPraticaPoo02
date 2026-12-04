package Ex01;

public class Carro {
    private String marca;
    private String modelo;
    private String cor;
    private int anoFabricado;

    private int potencia;
    private int cilindrada;
    private TipoCombustivel tipoCombustivel;
    private double consumoLitros100km;

    public Carro(String marca, String modelo, String cor, int anoFabricado, int potencia, int cilindrada, TipoCombustivel tipoCombustivel, double consumoLitros100km) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoFabricado = anoFabricado;
        this.potencia = potencia;
        this.cilindrada = cilindrada;
        this.tipoCombustivel = tipoCombustivel;
        this.consumoLitros100km = consumoLitros100km;
    }

    public int idade() {
        return 2026 - this.anoFabricado;
    }

    public void ligar() {

        if (idade() > 30) {
            switch (this.tipoCombustivel) {
                case DISEL:
                    System.out.println("Deita um pouco de fumo... Custa a pegar... O carro está ligado!");
                    System.out.println("Vrum-vrum-vrum");
                    break;

                case GASOLINA:
                    System.out.println("Custa a pegar... O carro está ligado!");
                    System.out.println("Vrum-vrum-vrum");
                    break;

                case GPL:
                    System.out.println("Custa a pegar... O carro está ligado!");
                    System.out.println("Vrum-Vrum-vrum");
                    break;
            }
        }

        if (idade() <= 30 && idade() > 0) {
            if (potencia >= 250) {
                System.out.println("O carro está ligado!");
                System.out.println("VRUUMMMMMMM");
            } else {
                System.out.println("O carro está ligado!");
                System.out.println("Vruummmmmmm");
            }
        }
    }

    public Carro corrida(Carro adversario) {

        if (this.potencia > adversario.potencia) {
           // Ganha o nosso carro por potencia
            return this;
        } else if (this.potencia < adversario.potencia) {
           // Ganha o carro adversario por potencia
            return adversario;
        } else {
            // Empate de cilindrade

            if (this.idade() < adversario.idade()) {
                // Ganhou o nosso carro por idade
                return this;
            } else if (this.idade() > adversario.idade()) {
                // Ganhou adversario por idade
                return adversario;
            } else {
                // Empate total
                return null;
            }
        }
    }

    public void exibirDetalhes() {
        System.out.println(this.marca + " | " + this.modelo + " | " +  anoFabricado);
    }
}
