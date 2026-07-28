package com.almoxarifado.almoxarifado_estoque.Controller;

import com.almoxarifado.almoxarifado_estoque.Model.Movimentacao;
import com.almoxarifado.almoxarifado_estoque.Model.Produto;
import com.almoxarifado.almoxarifado_estoque.Repository.MovimentacaoRepository;
import com.almoxarifado.almoxarifado_estoque.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;

@Controller
public class ProdutoController {

    private final ProdutoRepository produtoRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    @Autowired
    public ProdutoController(ProdutoRepository produtoRepository, MovimentacaoRepository movimentacaoRepository) {
        this.produtoRepository = produtoRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/produtos")
    public String listarProdutos(Model model) {
        model.addAttribute("produtos", produtoRepository.findAll());
        return "produtos";
    }

    @GetMapping("/produtos/novo")
    public String novoProduto(Model model) {
        model.addAttribute("produto", new Produto());
        return "produto-form";
    }

    @PostMapping("/produtos/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {
        if (produto.getQuantidade() == null) {
            produto.setQuantidade(0);
        }
        if (produto.getEstoqueMinimo() == null) {
            produto.setEstoqueMinimo(0);
        }
        produtoRepository.save(produto);
        return "redirect:/produtos";
    }

    @GetMapping("/produtos/editar/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtoRepository.findById(id).orElse(new Produto());
        model.addAttribute("produto", produto);
        return "produto-form";
    }

    @GetMapping("/produtos/excluir/{id}")
    public String excluirProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
        return "redirect:/produtos";
    }

    @GetMapping("/produtos/ajustar/{id}/mais")
    public String aumentarEstoque(@PathVariable Long id) {
        return ajustarEstoque(id, 1, "MAIS");
    }

    @GetMapping("/produtos/ajustar/{id}/menos")
    public String diminuirEstoque(@PathVariable Long id) {
        return ajustarEstoque(id, -1, "MENOS");
    }

    @GetMapping("/movimentacoes")
    public String listarMovimentacoes(Model model) {
        model.addAttribute("movimentacoes", movimentacaoRepository.findAll());
        return "movimentacoes";
    }

    @PostMapping("/movimentacoes/reset")
    public String resetarHistorico() {
        movimentacaoRepository.deleteAll();
        return "redirect:/movimentacoes";
    }

    private String ajustarEstoque(Long id, int delta, String tipo) {
        Produto produto = produtoRepository.findById(id).orElse(null);
        if (produto == null) {
            return "redirect:/produtos";
        }

        Integer estoqueAnterior = produto.getQuantidade() == null ? 0 : produto.getQuantidade();
        Integer estoqueNovo = estoqueAnterior + delta;
        if (estoqueNovo < 0) {
            estoqueNovo = 0;
        }

        produto.setQuantidade(estoqueNovo);
        produtoRepository.save(produto);

        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setProdutoId(produto.getId());
        movimentacao.setProdutoNome(produto.getNome());
        movimentacao.setTipo(tipo);
        movimentacao.setQuantidadeMudanca(delta);
        movimentacao.setEstoqueAnterior(estoqueAnterior);
        movimentacao.setEstoqueNovo(estoqueNovo);
        movimentacao.setDataHora(LocalDateTime.now());
        movimentacaoRepository.save(movimentacao);

        return "redirect:/produtos";
    }
}
