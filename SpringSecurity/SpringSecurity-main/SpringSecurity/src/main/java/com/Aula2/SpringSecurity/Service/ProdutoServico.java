package com.Aula2.SpringSecurity.Service;

import com.Aula2.SpringSecurity.Models.ProdutoModel;
import com.Aula2.SpringSecurity.Repository.ProdutoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoServico {

    @Autowired
    private ProdutoRepositorio repositorio;

    public ProdutoModel criar(ProdutoModel produto) {
        return repositorio.save(produto);
    }

    public List<ProdutoModel> listar(){
        return repositorio.findAll();
    }

    public ProdutoModel buscarPorID(Long id){
        return repositorio.findById(id).orElse(null);
    }

    public void excluir(Long id){
        repositorio.deleteById(id);
    }
}
