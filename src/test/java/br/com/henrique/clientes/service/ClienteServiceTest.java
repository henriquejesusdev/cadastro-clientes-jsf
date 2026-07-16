package br.com.henrique.clientes.service;

import br.com.henrique.clientes.entity.Cliente;
import br.com.henrique.clientes.entity.Endereco;
import br.com.henrique.clientes.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository repository;
    @InjectMocks
    private ClienteService service;
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("Henrique Augusto", "HENRIQUE@EMAIL.COM", "11999999999");
        cliente.setEndereco(new Endereco("Rua A", "10", "São Paulo", "SP", "01000-000"));
    }

    @Test
    void deveCadastrarClienteValido() {
        when(repository.buscarPorEmail("henrique@email.com")).thenReturn(Optional.empty());
        when(repository.salvar(cliente)).thenReturn(cliente);

        Cliente resultado = service.cadastrar(cliente);

        assertSame(cliente, resultado);
        assertEquals("henrique@email.com", resultado.getEmail());
        verify(repository).salvar(cliente);
    }

    @Test
    void naoDeveCadastrarEmailDuplicado() {
        when(repository.buscarPorEmail("henrique@email.com")).thenReturn(Optional.of(cliente));

        RegraNegocioException exception = assertThrows(
                RegraNegocioException.class, () -> service.cadastrar(cliente));

        assertEquals("Já existe um cliente cadastrado com este e-mail.", exception.getMessage());
        verify(repository, never()).salvar(any());
    }

    @Test
    void naoDeveCadastrarNomeVazio() {
        cliente.setNome(" ");
        assertThrows(RegraNegocioException.class, () -> service.cadastrar(cliente));
        verifyNoInteractions(repository);
    }

    @Test
    void naoDeveCadastrarEmailInvalido() {
        cliente.setEmail("email-invalido");
        assertThrows(RegraNegocioException.class, () -> service.cadastrar(cliente));
        verifyNoInteractions(repository);
    }

    @Test
    void deveListarClientes() {
        when(repository.listarTodos()).thenReturn(List.of(cliente));
        assertEquals(1, service.listarTodos().size());
    }
}
