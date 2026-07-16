package br.com.henrique.clientes.service;
import br.com.henrique.clientes.entity.Produto;
import br.com.henrique.clientes.repository.ProdutoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;
@ApplicationScoped
public class ProdutoService {
    @Inject private ProdutoRepository repository;
    @Transactional public Produto cadastrar(Produto produto){
        if(produto==null || produto.getNome()==null || produto.getNome().isBlank()) throw new RegraNegocioException("O nome do produto é obrigatório.");
        if(produto.getPreco()==null || produto.getPreco().compareTo(BigDecimal.ZERO)<=0) throw new RegraNegocioException("O preço deve ser maior que zero.");
        produto.setNome(produto.getNome().trim()); return repository.salvar(produto);
    }
    public List<Produto> listarTodos(){return repository.listarTodos();}
}
