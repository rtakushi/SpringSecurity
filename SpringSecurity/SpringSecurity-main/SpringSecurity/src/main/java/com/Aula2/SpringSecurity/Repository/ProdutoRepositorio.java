package com.Aula2.SpringSecurity.Repository;

import com.Aula2.SpringSecurity.Models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepositorio extends JpaRepository<ProdutoModel, Long> {
}
