package Ex05;

public class Pessoa {
    private String nome;
    private int idade;
    private String cidade;
    private String email;
    private String telemovel;

    public Pessoa(String nome, int idade, String cidade, String email, String telemovel) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
        this.email = email;
        this.telemovel = telemovel;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEmail() {
        return email;
    }

    public String getTelemovel() {
        return telemovel;
    }

    public void exibirDetalhes() {
        System.out.println(this.nome + " | " + this.idade + " | " + this.cidade + " | " + this.email + " | " + this.telemovel);
    }

}
