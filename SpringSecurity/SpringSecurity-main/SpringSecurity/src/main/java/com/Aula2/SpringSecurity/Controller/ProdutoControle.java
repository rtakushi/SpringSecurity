package com.Aula2.SpringSecurity.Controller;

import com.Aula2.SpringSecurity.Models.ProdutoModel;
import com.Aula2.SpringSecurity.Service.ProdutoServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Produtos")
public class ProdutoControle {

    @Autowired
    private ProdutoServico servico;

    @PostMapping
    public ProdutoModel criar(@RequestBody ProdutoModel produtoModel) {
        return servico.criar(produtoModel);
    }

    @GetMapping
    public List<ProdutoModel> listar(){
        return servico.listar();
    }

    @GetMapping("/{id}")
    public ProdutoModel buscar(@PathVariable Long id){
        return servico.buscarPorID(id);
    }

    @DeleteMapping
    public void excluir(@PathVariable Long id){
        servico.excluir(id);
    }
}
