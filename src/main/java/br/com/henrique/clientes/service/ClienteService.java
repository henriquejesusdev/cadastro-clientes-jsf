package br.com.henrique.clientes.service;

import br.com.henrique.clientes.entity.Cliente;
import br.com.henrique.clientes.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.regex.Pattern;

@ApplicationScoped
public class ClienteService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$",
            Pattern.CASE_INSENSITIVE
    );

    @Inject
    private ClienteRepository repository;

    @Transactional
    public Cliente cadastrar(Cliente cliente) {
        validar(cliente);

        String emailNormalizado = cliente.getEmail().trim().toLowerCase();
        if (repository.buscarPorEmail(emailNormalizado).isPresent()) {
            throw new RegraNegocioException("Já existe um cliente cadastrado com este e-mail.");
        }

        cliente.setNome(cliente.getNome().trim());
        cliente.setEmail(emailNormalizado);
        cliente.setTelefone(cliente.getTelefone().trim());
        cliente.getEndereco().setLogradouro(cliente.getEndereco().getLogradouro().trim());
        cliente.getEndereco().setNumero(cliente.getEndereco().getNumero() == null ? "S/N" : cliente.getEndereco().getNumero().trim());
        cliente.getEndereco().setCidade(cliente.getEndereco().getCidade().trim());
        cliente.getEndereco().setEstado(cliente.getEndereco().getEstado().trim().toUpperCase());
        cliente.getEndereco().setCep(cliente.getEndereco().getCep().trim());
        cliente.getEndereco().setCliente(cliente);
        return repository.salvar(cliente);
    }

    public List<Cliente> listarTodos() {
        return repository.listarTodos();
    }

    private void validar(Cliente cliente) {
        if (cliente == null) {
            throw new RegraNegocioException("Os dados do cliente são obrigatórios.");
        }
        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new RegraNegocioException("O nome é obrigatório.");
        }
        if (cliente.getNome().trim().length() < 3) {
            throw new RegraNegocioException("O nome deve possuir pelo menos 3 caracteres.");
        }
        if (cliente.getEmail() == null || !EMAIL_PATTERN.matcher(cliente.getEmail().trim()).matches()) {
            throw new RegraNegocioException("Informe um e-mail válido.");
        }
        if (cliente.getTelefone() == null || cliente.getTelefone().isBlank()) {
            throw new RegraNegocioException("O telefone é obrigatório.");
        }
        if (cliente.getEndereco() == null) {
            throw new RegraNegocioException("O endereço é obrigatório.");
        }
        if (cliente.getEndereco().getLogradouro() == null || cliente.getEndereco().getLogradouro().isBlank()) {
            throw new RegraNegocioException("O logradouro é obrigatório.");
        }
        if (cliente.getEndereco().getCidade() == null || cliente.getEndereco().getCidade().isBlank()) {
            throw new RegraNegocioException("A cidade é obrigatória.");
        }
        if (cliente.getEndereco().getEstado() == null || cliente.getEndereco().getEstado().trim().length() != 2) {
            throw new RegraNegocioException("O estado deve possuir 2 caracteres.");
        }
        if (cliente.getEndereco().getCep() == null || cliente.getEndereco().getCep().isBlank()) {
            throw new RegraNegocioException("O CEP é obrigatório.");
        }
    }
}
