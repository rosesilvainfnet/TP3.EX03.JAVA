class Produto {

    private String nome;
    private double preco;
    private int quantidadeEstoque;

    public Produto(String nome, double preco, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void alterarPreco(double novoPreco) {
        if (novoPreco >= 0) {
            this.preco = novoPreco;
            System.out.printf("\n-> PREÇO ATUALIZADO: O novo preço de %s é R$ %.2f\n", this.nome, this.preco);
        } else {
            System.out.println("\n-> ERRO: Preço não pode ser negativo.");
        }
    }

    public void alterarQuantidade(int novaQuantidade) {
        if (novaQuantidade >= 0) {
            this.quantidadeEstoque = novaQuantidade;
            System.out.printf("\n-> ESTOQUE ATUALIZADO: Nova quantidade de %s em estoque: %d\n", this.nome, this.quantidadeEstoque);
        } else {
            System.out.println("\n-> ERRO: A quantidade em estoque não pode ser negativa.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("\n--- INFORMAÇÕES DO PRODUTO ---");
        System.out.println("Nome: " + this.nome);
        System.out.printf("Preço: R$ %.2f\n", this.preco);
        System.out.println("Quantidade em Estoque: " + this.quantidadeEstoque + " unidades");
    }
}
public class SupermercadoApp {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Gerenciamento de Produtos ---");

        Produto arroz = new Produto("Arroz Branco 5kg", 25.00, 50);

        arroz.exibirInformacoes();

        arroz.alterarPreco(28.50);

        arroz.alterarQuantidade(120);

        arroz.exibirInformacoes();
    }
}
