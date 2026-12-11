
package realprojfiap.Model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;


public class Produto {
private Long id;
private String nome;
private String descricao;
private BigDecimal preco;
private LocalDateTime datadecadastro;
    
private Categoria categoria;



    public Produto() {
    }

    public Produto(Long id, String nome, String descricao, BigDecimal preco, LocalDateTime datadecadastro, Categoria categoria) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.datadecadastro = datadecadastro;
        this.categoria = categoria;
    }

    public Produto(String nome, String descricao, BigDecimal preco, LocalDateTime datadecadastro, Categoria categoria) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.datadecadastro = datadecadastro;
        this.categoria = categoria;
    }

    

    @Override
    public String toString() {
        return "Produto{"  + getNome() + 
                 ", " +getDescricao() + 
                ", preco = R$" + getPreco() 
               ;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + Objects.hashCode(this.nome);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Produto other = (Produto) obj;
        return Objects.equals(this.nome, other.nome);
    }

   
    /**
     * @return the id
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id the id to set
     * @return 
     */
    public Produto setId(Long id) {
        this.id = id;
        return this;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     * @return 
     */
    public Produto setNome(String nome) {
        this.nome = nome;
        return this;
    }

    /**
     * @return the descricao
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * @param descricao the descricao to set
     * @return 
     */
    public Produto setDescricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    /**
     * @return the preco
     */
    public BigDecimal getPreco() {
        return preco;
    }

    /**
     * @param preco the preco to set
     * @return 
     */
    public Produto setPreco(BigDecimal preco) {
        this.preco = preco;
        return this;
    }

    /**
     * @return the datadecadastro
     */
    public LocalDateTime getDatadecadastro() {
        return datadecadastro;
    }

    /**
     * @param datadecadastro the datadecadastro to set
     * @return 
     */
    public Produto setDatadecadastro(LocalDateTime datadecadastro) {
        this.datadecadastro = datadecadastro;
        return this;
    }

    /**
     * @return the categoria
     */
    public Categoria getCategoria() {
        return categoria;
    }

    /**
     * @param categoria the categoria to set
     * @return 
     */
    public Produto setCategoria(Categoria categoria) {
        this.categoria = categoria;
        return this;
    }
    
    
          
}
