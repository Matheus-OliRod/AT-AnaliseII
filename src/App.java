
// Classe padrão ao criar um projeto Java no VS Code
public class App {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(); // Nome refatorado para melhor compreensão (Tecnica 1)
        biblioteca.adicionarLivro("O Senhor dos Anéis", "J. R. R. Tolkien", 1954);
        biblioteca.adicionarLivro("Refatoração", "Martin Flower", 2020);

        Usuario usuario = new Usuario("Maria", "maria@gmail.com",21); // Nome refatorado

        biblioteca.realizarEmprestimo(usuario, "O Senhor dos Anéis");
        biblioteca.realizarEmprestimo(usuario, "Refatoração");

        biblioteca.listarEmprestimos();
    }
}
