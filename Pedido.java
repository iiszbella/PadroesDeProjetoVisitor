import java.util.List;

public class Pedido implements Ecommerce {

    private int numero;
    private Cliente cliente;
    private List<Produto> produtos;

    public Pedido(int numero, Cliente cliente, List<Produto> produtos) {
        this.numero = numero;
        this.cliente = cliente;
        this.produtos = produtos;
    }

    public int getNumero() { return numero; }
    public Cliente getCliente() { return cliente; }
    public List<Produto> getProdutos() { return produtos; }

    @Override
    public String aceitar(Visitor visitor) {
        return visitor.exibirPedido(this);
    }
}
