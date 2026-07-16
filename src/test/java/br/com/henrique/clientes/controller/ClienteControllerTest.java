package br.com.henrique.clientes.controller;

import br.com.henrique.clientes.entity.Cliente;
import br.com.henrique.clientes.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteControllerTest {

    @Mock
    private ClienteService service;
    @Spy
    @InjectMocks
    private ClienteController controller;

    @Test
    void deveInicializarFormularioELista() {
        when(service.listarTodos()).thenReturn(List.of());
        controller.inicializar();
        assertNotNull(controller.getCliente());
        assertNotNull(controller.getClientes());
    }

    @Test
    void deveSalvarEAtualizarLista() {
        Cliente cliente = new Cliente("João Silva", "joao@email.com", "11999999999");
        when(service.listarTodos()).thenReturn(List.of(cliente));
        doNothing().when(controller).adicionarMensagem(any(), anyString(), anyString());
        controller.setCliente(cliente);

        controller.salvar();

        verify(service).cadastrar(cliente);
        assertEquals(1, controller.getClientes().size());
        assertNotSame(cliente, controller.getCliente());
    }
}
