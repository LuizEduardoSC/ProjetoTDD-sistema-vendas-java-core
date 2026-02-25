package br.com.eduardo;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.com.eduardo.dao.ClienteDaoMock;
import br.com.eduardo.dao.IClienteDAO;
import br.com.eduardo.domain.Cliente;
import br.com.eduardo.exceptions.TipoChaveNaoEncontradaException;
import br.com.eduardo.services.ClienteService;
import br.com.eduardo.services.IClienteService;

public class ClienteServiceTest {

	private IClienteService clienteService;

	private Cliente cliente;

	public ClienteServiceTest() {
		IClienteDAO dao = new ClienteDaoMock();

		clienteService = new ClienteService(dao);
	}

	@Before
	public void init() {
		cliente = new Cliente();

		cliente.setCpf(123456789L);
		cliente.setNome("Eduardo");
		cliente.setCidade("São José dos Campos");
		cliente.setEstado("SP");
		cliente.setEnd("Rua das Flores");
		cliente.setNumero(123);
		cliente.setTel(123456789L);

	}

	@Test
	public void pesquisarCliente() {
		Cliente clienteConsultado = clienteService.buscarPorCpf(cliente.getCpf());
		Assert.assertNotNull(clienteConsultado);
	}

	@Test
	public void salvarCliente() throws TipoChaveNaoEncontradaException {
		Boolean retorno = clienteService.salvar(cliente);
		Assert.assertTrue(retorno);
	}

	@Test
	public void excluirCliente() {
		clienteService.excluir(cliente.getCpf());

	}

	@Test
	public void alterarCliente() throws TipoChaveNaoEncontradaException {
		cliente.setNome("Luiz Eduardo");
		clienteService.alterar(cliente);

		Assert.assertEquals("Luiz Eduardo", cliente.getNome());
	}
}
