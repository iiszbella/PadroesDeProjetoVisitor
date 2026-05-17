public class Produto implements Ecommerce {

    private int codigo;
    private String nome;
    private double preco;

    public Produto(int codigo, String nome, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    @Override
    public String aceitar(Visitor visitor) {
        return visitor.exibirProduto(this);
    }
}
