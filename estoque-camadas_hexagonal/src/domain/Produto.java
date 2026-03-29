package domain;

public class Produto {

    private String id;
    private String nome;
    private double preco;

    public Produto(String id, String nome, double preco) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID obrigatório.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preço inválido.");
        }

        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}