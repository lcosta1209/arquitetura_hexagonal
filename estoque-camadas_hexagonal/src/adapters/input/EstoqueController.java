package adapters.input;

import application.GerenciadorEstoque;
import ports.input.IGerenciadorEstoque;
import adapters.output.ProdutoRepositorioMemoria;
import domain.Produto;

public class EstoqueController {

    public static void main(String[] args) {

        ProdutoRepositorioMemoria repo = new ProdutoRepositorioMemoria();
        IGerenciadorEstoque gerenciador = new GerenciadorEstoque(repo);

        gerenciador.cadastrarProduto("p1", "Teclado", 200);
        gerenciador.cadastrarProduto("p2", "Mouse", 100);

        Produto p = gerenciador.consultarProduto("p2");
        System.out.println(p.getNome());

        System.out.println("Média: " + gerenciador.calcularPrecoMedio());
    }
}