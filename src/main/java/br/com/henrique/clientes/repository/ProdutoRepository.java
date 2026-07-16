package br.com.henrique.clientes.repository;

import br.com.henrique.clientes.entity.Produto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProdutoRepository {
    @PersistenceContext(unitName = "clientesPU")
    private EntityManager em;

    public Produto salvar(Produto produto) {
        if (produto.getId() == null) {
            em.persist(produto);
            return produto;
        }
        return em.merge(produto);
    }

    public Optional<Produto> buscarPorId(Long id) {
        return Optional.ofNullable(em.find(Produto.class, id));
    }

    public List<Produto> listarTodos() {
        return em.createQuery("select p from Produto p order by p.nome", Produto.class).getResultList();
    }
}
