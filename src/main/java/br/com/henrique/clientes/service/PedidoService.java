package br.com.henrique.clientes.service;
import br.com.henrique.clientes.entity.Cliente;
import br.com.henrique.clientes.entity.Pedido;
import br.com.henrique.clientes.entity.Produto;
import br.com.henrique.clientes.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
@ApplicationScoped
public class PedidoService {
    @Inject private PedidoRepository repository;
    @Transactional public Pedido criar(Cliente cliente, Produto produto){
        if(cliente==null || cliente.getId()==null) throw new RegraNegocioException("Selecione um cliente persistido.");
        if(produto==null || produto.getId()==null) throw new RegraNegocioException("Selecione um produto persistido.");
        Pedido pedido=new Pedido(); cliente.adicionarPedido(pedido); pedido.adicionarProduto(produto); return repository.salvar(pedido);
    }
}
