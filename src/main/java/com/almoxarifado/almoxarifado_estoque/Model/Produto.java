package com.almoxarifado.almoxarifado_estoque.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String categoria;
    private BigDecimal preco;
    private Integer quantidade;
    private Integer estoqueMinimo;

    public boolean isEstoqueBaixo() {
        return quantidade != null && estoqueMinimo != null && quantidade < estoqueMinimo;
    }
}
