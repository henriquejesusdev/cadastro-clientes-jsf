package br.com.henrique.clientes.repository;

import br.com.henrique.clientes.entity.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteRepositoryTest {

    @Mock private EntityManager entityManager;
    @Mock private TypedQuery<Cliente> query;
    @InjectMocks private ClienteRepository repository;

    @Test
    void devePersistirCliente() {
        Cliente cliente = new Cliente("Maria Silva", "maria@email.com", "11900000000");
        assertSame(cliente, repository.salvar(cliente));
        verify(entityManager).persist(cliente);
    }

    @Test
    void deveListarTodosOrdenadosPorNome() {
        List<Cliente> clientes = List.of(new Cliente("Ana", "ana@email.com", "111"));
        when(entityManager.createQuery("SELECT c FROM Cliente c ORDER BY c.nome", Cliente.class)).thenReturn(query);
        when(query.getResultList()).thenReturn(clientes);
        assertEquals(clientes, repository.listarTodos());
    }

    @Test
    void deveBuscarPorEmail() {
        Cliente cliente = new Cliente("Ana", "ana@email.com", "111");
        when(entityManager.createQuery(anyString(), eq(Cliente.class))).thenReturn(query);
        when(query.setParameter("email", "ana@email.com")).thenReturn(query);
        when(query.getResultStream()).thenReturn(Stream.of(cliente));
        Optional<Cliente> resultado = repository.buscarPorEmail("ana@email.com");
        assertTrue(resultado.isPresent());
    }
}
