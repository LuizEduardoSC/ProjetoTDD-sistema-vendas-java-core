/**
 * 
 */
package br.com.eduardo.services;

import br.com.eduardo.domain.Cliente;
import br.com.eduardo.exceptions.TipoChaveNaoEncontradaException;

/**
 * 
 */
public interface IClienteService {

	Boolean salvar(Cliente cliente) throws TipoChaveNaoEncontradaException;

	Cliente buscarPorCpf(Long cpf);

	void excluir(Long cpf);

	void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException;

}
