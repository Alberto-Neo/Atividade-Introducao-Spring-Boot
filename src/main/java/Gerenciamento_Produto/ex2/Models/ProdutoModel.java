package Gerenciamento_Produto.ex2.Models;

import Gerenciamento_Produto.ex2.Enum.Role;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity(name = "produto") // define q essa classe sera a entidade
@Table(name = "tb_produto") // sera o nome da tabela no banco

public class ProdutoModel {

    @Id // a variavel abaixo sera definida como um ID para o banco
    @GeneratedValue(strategy = GenerationType.IDENTITY) // gera um valor para esse ID
    private long id;

    @Column(name = "c_produto")
    private String nome;

    @Column(name = "c_preco")
    private BigDecimal preco;

    @Column (name = "c_estoque")
    private Integer estoque;


    private Role login;
    private String password;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}
