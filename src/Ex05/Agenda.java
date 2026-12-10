package Ex05;

public class Agenda {
    private int anoCriacao = 2025;
    private Pessoa[] listaContactos = null;

    public Agenda(int listaTamanho) {
        this.listaContactos = new Pessoa[listaTamanho];

    }

    public void adicionarPessoa(Pessoa pessoaNova) {
        for (int i = 0; i < this.listaContactos.length; i++) {
            if (this.listaContactos[i] == null) {
                this.listaContactos[i] = pessoaNova;
                this.listaContactos[i].exibirDetalhes();
                return;
            }
        }
    }

    public void listarContactos() {
        for (int i = 0; i < listaContactos.length; i++) {
            if(this.listaContactos[i] != null) {
                this.listaContactos[i].exibirDetalhes();
            }
        }
    }

    public void pesquisarContactos(String cidadePesquisa) {
        for (int i = 0; i < listaContactos.length; i++) {
            if (this.listaContactos[i] != null) {
                if (cidadePesquisa.equalsIgnoreCase(this.listaContactos[i].getCidade())) {
                    this.listaContactos[i].exibirDetalhes();
                }
            }
        }
    }

}
