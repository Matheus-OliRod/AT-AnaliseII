import java.util.ArrayList;

public class Biblioteca {
    public ArrayList<Livro> livros = new ArrayList<>();
    public ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    // Tecnica 3: Inline method
    public void adicionarLivro(String titulo, String autor, int ano) {
        livros.add(new Livro(titulo, autor, ano));
    }

    public void realizarEmprestimo(Usuario usuario, String tituloLivro) {

        for(Livro livro : livros) {
            if(livro.getTitulo().equals(tituloLivro) && livro.getDisponivel()) {
                Emprestimo emprestimo = new Emprestimo(usuario, livro, "10/09/2025"); // Movendo metodos (Tecnica 6)
                livro.mudarDisponivel();
                emprestimos.add(emprestimo);
                System.out.println("Emprestimo realizado: " + usuario.getNome() + " pegou " + livro.getTitulo());
                return;
            }
        }
        System.out.println("Livro não disponível.");
    }

    // Tecnica 3? Exemplo
    public void listarEmprestimos() {
        emprestimos.stream().forEach(emprestimo -> System.out.println("Usuário: " + emprestimo.getUsuario().getNome() + " - Livro: " + emprestimo.getLivro().getTitulo() + " - Data: " + emprestimo.getData()));
    }

    public void relatorioLivros() {
        for(Livro livro : livros) {
            System.out.println(livro.getTitulo() + " - " + livro.getAutor() + " (" + livro.getAno() + ")");
        }
    }
}
