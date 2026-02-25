/**
 * 
 */
package br.com.eduardo.dao;

import br.com.eduardo.dao.generics.GenericDAO;
import br.com.eduardo.domain.Cliente;

/**
 * 
 */
public class ClienteDAO extends GenericDAO<Cliente> implements IClienteDAO {

	@Override
	public Class<Cliente> getTipoClasse() {
		// TODO Auto-generated method stub
		return Cliente.class;
	}

	@Override
	public void atualiarDados(Cliente entity, Cliente entityCadastrado) {
		// TODO Auto-generated method stub
		
	}

	

}
