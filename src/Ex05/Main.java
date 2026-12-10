package Ex05;

public class Main {
    public static void main(String[] args) {
        Pessoa Rafael = new Pessoa("Rafael", 34, "Penafiel", "rafael@exemplo.com", "999888666");
        Pessoa Robson = new Pessoa("Robson", 27, "Porto", "robson@exemplo.com", "999000222");
        Pessoa Carlos = new Pessoa("Carlos", 39, "Maia", "carlos@exemplo.com", "922333444");
        Pessoa Egwaldino = new Pessoa("Egwaldino", 23, "Oliveira do Douro", "egwaldino@exemplo.com", "900321334");

        Agenda agendaAmigos = new Agenda(4);

        System.out.println("************** AGENDA DE AMIGOS **************\n");
        agendaAmigos.adicionarPessoa(Rafael);
        agendaAmigos.adicionarPessoa(Egwaldino);

        System.out.println("\n**********************************************\n");
        agendaAmigos.listarContactos();

        System.out.println("\n**********************************************\n");
        agendaAmigos.adicionarPessoa(Robson);
        agendaAmigos.adicionarPessoa(Carlos);

        System.out.println("\n**********************************************\n");
        agendaAmigos.listarContactos();

        System.out.println("\n**********************************************\n");
        agendaAmigos.pesquisarContactos("Porto");
    }
}
