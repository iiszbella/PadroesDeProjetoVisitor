public class EcommerceVisitor implements Visitor {

    public String exibir(Ecommerce ecommerce) {
        return ecommerce.aceitar(this);
    }

    @Override
    public String exibirProduto(Produto produto) {
        return "Produto{" +
                "codigo=" + produto.getCodigo() +
                ", nome='" + produto.getNome() + '\'' +
                ", preco=" + produto.getPreco() +
                '}';
    }

    @Override
    public String exibirCliente(Cliente cliente) {
        return "Cliente{" +
                "id=" + cliente.getId() +
                ", nome='" + cliente.getNome() + '\'' +
                '}';
    }

    @Override
    public String exibirPedido(Pedido pedido) {
        double total = pedido.getProdutos().stream()
                .mapToDouble(Produto::getPreco)
                .sum();

        return "Pedido{" +
                "numero=" + pedido.getNumero() +
                ", cliente=" + pedido.getCliente().getNome() +
                ", total=" + total +
                '}';
    }
}
