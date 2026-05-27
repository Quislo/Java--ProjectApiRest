package com.produtos.apirest.crontroller;

import com.produtos.apirest.model.Produto;
import com.produtos.apirest.repository.ProdutoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api")
public class ProdutoController {

    @Autowired
    ProdutoRepository produtoRepository;

    @Operation(summary = "Busca todos os produtos")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de produtos trazidos com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Erro ao buscar lista de produtos!")
    })
    @GetMapping("/produtos")
    public List<Produto> listaProdutos(){
        return produtoRepository.findAll();
    }

    @Operation(summary = "Busca produto por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Busca produto por id"),
            @ApiResponse(responseCode = "400", description = "Id do Produto não localizado")
    }
    )
    @GetMapping("/produto/{id}")
    public Produto listaProdutoId(@PathVariable(value = "id") Long id){
        return produtoRepository.findById(id).orElse(null);
    }

    @Operation(summary = "Cadastro de produtos")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto cadastrado com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Erro ao cadastrar Produto")
    })
    @PostMapping("/produto")
    public Produto salvarProduto(@RequestBody Produto produto){
        produto.setId(null);
        return produtoRepository.save(produto);
    }

    @Operation(summary = "Deletar produto pelo id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto deletado com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Produto não encontrado")
    })
    @DeleteMapping("/produto/{id}")
    public void  deletarProduto(@PathVariable Long id){
         produtoRepository.deleteById(id);
    }


    @Operation(summary = "Atualizar produto pelo id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Erro ao atualizar produto")
    })
    @PutMapping("/produto")
    public Produto atualizarProduto(@RequestBody Produto produto){
        return produtoRepository.save(produto);
    }


}
