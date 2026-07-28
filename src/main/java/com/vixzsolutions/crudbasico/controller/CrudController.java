package com.vixzsolutions.crudbasico.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.vixzsolutions.crudbasico.service.CrudService;
import com.vixzsolutions.crudbasico.model.Cliente;


import com.vixzsolutions.crudbasico.model.Produto;

@CrossOrigin(origins = "*")
@RequestMapping("/crud")
@RestController


public class CrudController {


    @Autowired
    private CrudService servicep;

    // produtos

    @PostMapping("/addprodutos")
    public Produto controllerAdd(@RequestBody Produto p) {
        return servicep.adicionarP(p);
    }

    @GetMapping("")
    public List<Produto> controllerMostrarP() {
        return servicep.mostrarP();
    }

    @DeleteMapping("/produtos/{id}")
    public void controllerdelete(@PathVariable Long id) {
        servicep.deletarP(id);
    }

    // clientes

    @GetMapping("/clientes") 
    public List<Cliente> controllerMostrarC() {
        return servicep.mostrarC();
    }

    @PostMapping("/addclientes") 
    public Cliente controllerAddc(@RequestBody Cliente c) {
        return servicep.adicionarC(c);
    }

    @DeleteMapping("/clientes/{id}")
    public void controllerdeleteC(@PathVariable Long id) {
        servicep.deletarC(id);
    }

   

    
}
