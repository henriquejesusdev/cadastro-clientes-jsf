package br.com.henrique.clientes.service;

import br.com.henrique.clientes.entity.*;
import br.com.henrique.clientes.repository.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {
    @Mock
    PedidoRepository repository;
    @InjectMocks
    PedidoService service;

    @Test
    void deveCriarPedido() {
        Cliente c = new Cliente();
        c.setId(1L);
        Produto p = new Produto("Mouse", new BigDecimal("50"));
        p.setId(2L);
        when(repository.salvar(any())).thenAnswer(i -> i.getArgument(0));
        Pedido pedido = service.criar(c, p);
        assertSame(c, pedido.getCliente());
        assertTrue(pedido.getProdutos().contains(p));
    }

    @Test
    void deveExigirClientePersistido() {
        assertThrows(RegraNegocioException.class, () -> service.criar(new Cliente(), new Produto()));
        verifyNoInteractions(repository);
    }
}
