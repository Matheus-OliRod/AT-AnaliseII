public class Usuario {
    private String nome;
    private int idade;
    private String email;

    public Usuario(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    // =========== Getters e Setters =========== //

    public void mudarNome(String novoNome) {
        nome = novoNome;
    }

    public String getNome() {
        return nome;
    }

    public void mudarEmail(String novoEmail) {
        email = novoEmail;
    }

    public String getEmail() {
        return email;
    }

    public void mudarIdade(int novaIdade) {
        idade = novaIdade;
    }

    public int getIdade() {
        return idade;
    }

    // Possivelmente método removivel por não ser usado no código
    public void enviarEmail(String mensagem) {
        System.out.println("Enviando email para " + email + ": " + mensagem);
    }
}
