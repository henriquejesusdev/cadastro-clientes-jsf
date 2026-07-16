package br.com.henrique.clientes.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void devePossuirMapeamentoJpa() throws NoSuchFieldException {
        assertTrue(Cliente.class.isAnnotationPresent(Entity.class));
        assertEquals("clientes", Cliente.class.getAnnotation(Table.class).name());
        Field id = Cliente.class.getDeclaredField("id");
        assertTrue(id.isAnnotationPresent(Id.class));
    }

    @Test
    void deveCriarDataAutomaticamente() {
        Cliente cliente = new Cliente();
        assertNotNull(cliente.getCriadoEm());
    }
}
