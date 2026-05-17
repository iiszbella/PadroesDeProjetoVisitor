import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class EcommerceTest {

    @Test
    public void deveExibirProduto() {
        Produto produto = new Produto(1, "Notebook", 3500.0);
        EcommerceVisitor visitor = new EcommerceVisitor();

        String resultado = visitor.exibirProduto(produto);
        System.out.println("Teste Produto → " + resultado);

        assertTrue(resultado.contains("Notebook"));
        assertTrue(resultado.contains("3500.0"));
    }

    @Test
    public void deveExibirCliente() {
        Cliente cliente = new Cliente(101, "Isabella");
        EcommerceVisitor visitor = new EcommerceVisitor();

        String resultado = visitor.exibirCliente(cliente);
        System.out.println("Teste Cliente → " + resultado);

        assertTrue(resultado.contains("Isabella"));
        assertTrue(resultado.contains("101"));
    }

    @Test
    public void deveExibirPedidoComProdutos() {
        Produto p1 = new Produto(1, "Notebook", 3500.0);
        Produto p2 = new Produto(2, "Mouse", 150.0);
        Cliente cliente = new Cliente(101, "Isabella");
        Pedido pedido = new Pedido(5001, cliente, Arrays.asList(p1, p2));

        EcommerceVisitor visitor = new EcommerceVisitor();

        String resultado = visitor.exibirPedido(pedido);
        System.out.println("Teste Pedido → " + resultado);

        assertTrue(resultado.contains("5001"));
        assertTrue(resultado.contains("Isabella"));
        assertTrue(resultado.contains("3650.0"));
    }

    @Test
    public void deveExibirPedidoSemProdutos() {
        Cliente cliente = new Cliente(102, "Carlos");
        Pedido pedido = new Pedido(5002, cliente, Arrays.asList());

        EcommerceVisitor visitor = new EcommerceVisitor();

        String resultado = visitor.exibirPedido(pedido);
        System.out.println("Teste Pedido sem produtos → " + resultado);

        assertTrue(resultado.contains("5002"));
        assertTrue(resultado.contains("Carlos"));
        assertTrue(resultado.contains("0.0"));
    }

    @Test
    public void deveExibirUsandoMetodoGenerico() {
        Produto produto = new Produto(3, "Teclado", 200.0);
        Cliente cliente = new Cliente(103, "Mariana");
        Pedido pedido = new Pedido(5003, cliente, Arrays.asList(produto));

        EcommerceVisitor visitor = new EcommerceVisitor();

        System.out.println("Teste genérico Produto → " + visitor.exibir(produto));
        System.out.println("Teste genérico Cliente → " + visitor.exibir(cliente));
        System.out.println("Teste genérico Pedido → " + visitor.exibir(pedido));

        assertTrue(visitor.exibir(produto).contains("Teclado"));
        assertTrue(visitor.exibir(cliente).contains("Mariana"));
        assertTrue(visitor.exibir(pedido).contains("200.0"));
    }
}
