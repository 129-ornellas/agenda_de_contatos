public class Contato {

    // atributos sempre privados para serem passados por getters e setters
    private String nome;
    private String celular;
    private String endereco;

    // é interessante criar um constructor vazio para a instancia poder ser criada
    // sem passar parâmetros
    public Contato() {
    }

    // é interessante criar um constructor passando os atributos logo de cara, pois
    // permite a criação da instancia com todos os atributos
    public Contato(String nome, String celular, String endereco) {
        this.nome = nome;
        this.celular = celular;
        this.endereco = endereco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getCelular() {
        return this.celular;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getEndereco() {
        return this.endereco;
    }

    // O @Override é uma anotação em Java que você coloca antes de um método para
    // indicar que ele está sobrescrevendo um método da superclasse
    @Override
    // No seu caso: toString()
    // Toda classe em Java herda implicitamente de Object.
    // Object tem um método chamado toString().
    
    public String toString() {
        return "Nome: " + nome + ", Celular: " + celular + ", Endereço: " + endereco;
    }

}
