package br.com.henrique.clientes.controller;

import br.com.henrique.clientes.entity.Cliente;
import br.com.henrique.clientes.service.ClienteService;
import br.com.henrique.clientes.service.RegraNegocioException;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class ClienteController implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Inject
    private ClienteService service;

    private Cliente cliente;
    private List<Cliente> clientes;

    @PostConstruct
    public void inicializar() {
        novoCliente();
        atualizarLista();
    }

    public void salvar() {
        try {
            service.cadastrar(cliente);
            adicionarMensagem(FacesMessage.SEVERITY_INFO, "Sucesso", "Cliente cadastrado com sucesso.");
            novoCliente();
            atualizarLista();
        } catch (RegraNegocioException e) {
            adicionarMensagem(FacesMessage.SEVERITY_WARN, "Validação", e.getMessage());
        } catch (Exception e) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Não foi possível cadastrar o cliente.");
        }
    }

    public void novoCliente() {
        cliente = new Cliente();
    }

    private void atualizarLista() {
        clientes = new ArrayList<>(service.listarTodos());
    }

    protected void adicionarMensagem(FacesMessage.Severity severity, String titulo, String detalhe) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, titulo, detalhe));
    }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public List<Cliente> getClientes() { return clientes; }
}
