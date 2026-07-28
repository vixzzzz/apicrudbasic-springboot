package com.vixzsolutions.crudbasico.service;

import java.util.List;

import com.vixzsolutions.crudbasico.respository.ClienteRepository;
import com.vixzsolutions.crudbasico.respository.ProdutoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vixzsolutions.crudbasico.model.*;
@Service
public class CrudService {

   @Autowired
   ProdutoRepository servicerep;

   @Autowired
   ClienteRepository servicecl;


    public Produto adicionarP(Produto p) {
        return servicerep.save(p);
    }
  
    public void deletarP(Long p) {
     servicerep.deleteById(p);
    }

    public List<Produto> mostrarP() {
        return servicerep.findAll();
    }

    public Cliente adicionarC (Cliente c) {
        return servicecl.save(c);
    }

    public void deletarC(Long c) {
        servicecl.deleteById(c);
    }

    public List<Cliente> mostrarC() {
        return servicecl.findAll();
    }

    
    
}
