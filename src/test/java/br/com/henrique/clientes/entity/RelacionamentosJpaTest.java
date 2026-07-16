package br.com.henrique.clientes.entity;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
class RelacionamentosJpaTest {
    @Test void deveVincularEnderecoAoCliente(){
        Cliente cliente=new Cliente(); Endereco endereco=new Endereco("Rua A","10","São Paulo","SP","01000-000");
        cliente.setEndereco(endereco);
        assertSame(endereco, cliente.getEndereco()); assertSame(cliente, endereco.getCliente());
    }
    @Test void deveVincularPedidoAoCliente(){
        Cliente cliente=new Cliente(); Pedido pedido=new Pedido(); cliente.adicionarPedido(pedido);
        assertTrue(cliente.getPedidos().contains(pedido)); assertSame(cliente,pedido.getCliente());
    }
    @Test void deveRelacionarPedidoEProdutoECalcularTotal(){
        Pedido pedido=new Pedido(); Produto p1=new Produto("Teclado",new BigDecimal("100.00")); Produto p2=new Produto("Mouse",new BigDecimal("50.00"));
        pedido.adicionarProduto(p1); pedido.adicionarProduto(p2);
        assertEquals(new BigDecimal("150.00"),pedido.getTotal()); assertTrue(p1.getPedidos().contains(pedido));
    }
}
