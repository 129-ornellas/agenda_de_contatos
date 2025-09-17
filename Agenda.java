import java.util.ArrayList;
import java.util.List;

public class Agenda {
    // Generics ( < > ) em Java são uma forma de dizer para uma classe, interface ou
    // método qual é o tipo de dado com o qual ela deve trabalhar
    // ou seja, nesse caso, estou dizendo que o atributo contatos é uma lista que só
    // aceita objetos do tipo Contato
    private List<Contato> contatos;

    // é necessário inicializar a lista
    public Agenda() {
        this.contatos = new ArrayList<>();
    }

    public Contato criarContato(String nome, String celular, String endereco){
        Contato contato = new Contato();
        contato.setNome(nome);
        contato.setCelular(celular);
        contato.setEndereco(endereco);
        contatos.add(contato); 
        return contato;
    }

    public List<Contato> listarContatos(){
        return this.contatos;
    }

    public void listarContatosDiretamente() {
        for (Contato c : contatos) {
            System.out.println(c);
        }
    }

    public void removerContato(String nome) {
        for (int i = 0; i < contatos.size(); i++) {
            if (contatos.get(i).getNome().equals(nome)) {
                contatos.remove(i);
                break; // remove só o primeiro encontrado
            }
        }
    }
    
    public void editarContato(String nome, String novoNome, String novoCelular, String novoEndereco){
        for (Contato c : contatos) {
            if (c.getNome().equals(nome)) { // encontra pelo nome
                c.setNome(novoNome);
                c.setCelular(novoCelular);
                c.setEndereco(novoEndereco);
                break;
            }
        }
    }
}
