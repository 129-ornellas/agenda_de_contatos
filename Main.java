public class Main {
    public static void main(String[] args) {
        Agenda minhaAgenda = new Agenda();

        minhaAgenda.criarContato("Marcos", "21999955874", "Travessa das acácias - SG");
        minhaAgenda.criarContato("João", "21999998888", "Rua das Flores - RJ");
        minhaAgenda.criarContato("Ana", "21988776655", "Av. Brasil - RJ");

        System.out.println("Lista de contatos:");
        minhaAgenda.listarContatosDiretamente();

        minhaAgenda.editarContato("João", "João Silva", "21911112222", "Rua Nova - RJ");

        System.out.println("\nLista após editar João:");
        minhaAgenda.listarContatosDiretamente();

        minhaAgenda.removerContato("Ana");

        System.out.println("\nLista após remover Ana:");
        minhaAgenda.listarContatosDiretamente();
    }
}