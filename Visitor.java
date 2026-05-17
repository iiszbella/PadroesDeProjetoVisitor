public interface Visitor {
    String exibirProduto(Produto produto);
    String exibirCliente(Cliente cliente);
    String exibirPedido(Pedido pedido);
}
