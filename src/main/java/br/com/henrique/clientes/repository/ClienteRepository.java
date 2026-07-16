package br.com.henrique.clientes.repository;

import br.com.henrique.clientes.entity.Cliente;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ClienteRepository {

    @PersistenceContext(unitName = "clientesPU")
    private EntityManager entityManager;

    public Cliente salvar(Cliente cliente) {
        entityManager.persist(cliente);
        return cliente;
    }

    public List<Cliente> listarTodos() {
        return entityManager.createQuery(
                "SELECT c FROM Cliente c ORDER BY c.nome", Cliente.class
        ).getResultList();
    }

    public Optional<Cliente> buscarPorEmail(String email) {
        return entityManager.createQuery(
                        "SELECT c FROM Cliente c WHERE LOWER(c.email) = LOWER(:email)", Cliente.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }
}
