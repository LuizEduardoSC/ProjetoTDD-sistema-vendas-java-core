/**
 * 
 */
package br.com.eduardo;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.com.eduardo.dao.ClienteDaoMock;
import br.com.eduardo.dao.IClienteDAO;
import br.com.eduardo.domain.Cliente;
import br.com.eduardo.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author Eduardo
 */
public class ClienteDAOTest {

	private IClienteDAO clienteDao;

	private Cliente cliente;

	public ClienteDAOTest() {
		clienteDao = new ClienteDaoMock();

	}

	@Before
	public void init() throws TipoChaveNaoEncontradaException {
		cliente = new Cliente();

		cliente.setCpf(123456789L);
		cliente.setNome("Eduardo");
		cliente.setCidade("São José dos Campos");
		cliente.setEstado("SP");
		cliente.setEnd("Rua das Flores");
		cliente.setNumero(123);
		cliente.setTel(123456789L);

		clienteDao.cadastrar(cliente);
	}

	@Test
	public void pesquisarCliente() {

		Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
		Assert.assertNotNull(clienteConsultado);
	}
	
	@Test
	public void salvarCliente() throws TipoChaveNaoEncontradaException {
		Boolean retorno = clienteDao.cadastrar(cliente);
		Assert.assertTrue(retorno);
		
	}
	
	@Test
	public void excluirCliente() {
		clienteDao.excluir(cliente.getCpf());
	}
	
	@Test
	public void alterarCliente() throws TipoChaveNaoEncontradaException {
		cliente.setNome("Luiz Eduardo");
		clienteDao.alterar(cliente);
		
		Assert.assertEquals("Luiz Eduardo", cliente.getNome());
	}

}
