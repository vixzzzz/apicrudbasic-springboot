package com.vixzsolutions.crudbasico.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.vixzsolutions.crudbasico.respository.ProdutoRepository;
import com.vixzsolutions.crudbasico.service.CrudService;

import jakarta.websocket.server.PathParam;

import com.vixzsolutions.crudbasico.model.Produto;

@CrossOrigin(origins = "*")
@RequestMapping("/crud")
@RestController


public class CrudController {


    @Autowired
    private CrudService servicep;

    @PostMapping("/addprodutos")
    public Produto controllerAdd(@RequestBody Produto p) {
        return servicep.adicionarP(p);
    }

    @GetMapping("")
    public List<Produto> controllerMostrarP() {
        return servicep.mostrarP();
    }

    @DeleteMapping("/{id}")
    public void controllerdelete(@PathVariable Long id) {
        servicep.deletarP(id);
    }

   

    
}
