package br.com.henrique.clientes.repository;

import br.com.henrique.clientes.entity.Pedido;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class PedidoRepository {
    @PersistenceContext(unitName = "clientesPU")
    private EntityManager em;

    public Pedido salvar(Pedido pedido) {
        if (pedido.getId() == null) {
            em.persist(pedido);
            return pedido;
        }
        return em.merge(pedido);
    }

    public List<Pedido> listarPorCliente(Long clienteId) {
        return em.createQuery(
                "select distinct p from Pedido p left join fetch p.produtos where p.cliente.id = :id order by p.criadoEm desc",
                Pedido.class).setParameter("id", clienteId).getResultList();
    }
}
