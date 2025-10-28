public class Livro {
    private String titulo; // Encapsulando campos (Tecnica 4)
    private String autor;
    private int ano;
    private boolean disponivel;

    // Extração de classe (Tecnica 5)
    public Livro(String titulo, String autor, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this. disponivel = true;
    }

    // =========== Getters e Setters =========== //

    public void mudarTitulo(String novoTitulo) {
        titulo = novoTitulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void mudarAutor(String novoAutor) {
        autor = novoAutor;
    }

    public String getAutor() {
        return autor;
    }

    public void mudarAno(int novoAno) {
        ano = novoAno;
    }

    public int getAno() {
        return ano;
    }

    public void mudarDisponivel() {
        disponivel = !disponivel; // Não precisa de argumentos por ter apenas dois possiveis valores
    }

    public boolean getDisponivel() {
        return disponivel;
    }
}
