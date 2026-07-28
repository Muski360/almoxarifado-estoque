package com.almoxarifado.almoxarifado_estoque.Repository;

import com.almoxarifado.almoxarifado_estoque.Model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
