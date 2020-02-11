package com.labs.clients.api.dao;

import org.springframework.data.repository.CrudRepository;

import com.labs.clients.api.model.Cliente;

public interface IClienteDao extends CrudRepository<Cliente, Long>{

}
