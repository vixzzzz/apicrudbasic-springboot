package com.vixzsolutions.crudbasico.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vixzsolutions.crudbasico.model.Cliente;


@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long>{
    
}
