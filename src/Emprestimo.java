public class Emprestimo {
    private Usuario usuario;
    private Livro livro;
    private String data;

    public Emprestimo(Usuario usuario, Livro livro, String data) {
        this.usuario = usuario;
        this.livro = livro;
        this.data = data;
    }

    // =========== Getters e Setters =========== //

    public void mudarUsuario(Usuario novoUsuario) {
        usuario = novoUsuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void mudarLivro(Livro novoLivro) {
        livro = novoLivro;
    }

    public Livro getLivro() {
        return livro;
    }

    public void mudarData(String novaData) {
        data = novaData;
    }

    public String getData() {
        return data;
    }
}
