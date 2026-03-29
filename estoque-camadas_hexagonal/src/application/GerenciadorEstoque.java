package application;

import java.util.List;

import domain.Estoque;
import domain.Produto;
import ports.input.IGerenciadorEstoque;
import ports.output.IProdutoRepositorio;

public class GerenciadorEstoque implements IGerenciadorEstoque {

    private IProdutoRepositorio repositorio;
    private Estoque estoque;

    public GerenciadorEstoque(IProdutoRepositorio repositorio) {
        this.repositorio = repositorio;
        this.estoque = new Estoque();
    }

    public void cadastrarProduto(String id, String nome, double preco) {
        Produto produto = new Produto(id, nome, preco);
        repositorio.salvar(produto);
    }

    public Produto consultarProduto(String id) {
        return repositorio.buscarPorId(id);
    }

    public void excluirProduto(String id) {
        Produto produto = repositorio.buscarPorId(id);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }
        repositorio.excluirPorId(id);
    }

    public double calcularPrecoMedio() {
        List<Produto> produtos = repositorio.listarTodos();
        return estoque.calcularPrecoMedio(produtos);
    }
}