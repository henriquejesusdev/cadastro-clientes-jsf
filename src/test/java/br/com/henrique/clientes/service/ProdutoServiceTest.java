package br.com.henrique.clientes.service;

import br.com.henrique.clientes.entity.Produto;
import br.com.henrique.clientes.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {
    @Mock
    ProdutoRepository repository;
    @InjectMocks
    ProdutoService service;

    @Test
    void deveCadastrarProdutoValido() {
        Produto p = new Produto("Notebook", new BigDecimal("3500"));
        when(repository.salvar(p)).thenReturn(p);
        assertSame(p, service.cadastrar(p));
        verify(repository).salvar(p);
    }

    @Test
    void naoDeveCadastrarPrecoInvalido() {
        Produto p = new Produto("Notebook", BigDecimal.ZERO);
        assertThrows(RegraNegocioException.class, () -> service.cadastrar(p));
        verifyNoInteractions(repository);
    }
}
