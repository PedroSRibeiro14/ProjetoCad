
package realprojfiap.Repositório;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Vector;
import javax.swing.JOptionPane;
import realprojfiap.Model.Categoria;
import realprojfiap.Model.Produto;

public class ProdutoCollectionRepository {
    
private static List<Produto> produtos;

static { 
        produtos = new Vector<>();
        
        Produto celular = new Produto();
        
        celular.setNome("Iphone 16")
                .setPreco(BigDecimal.valueOf(8000))
                .setCategoria(CategoriaCollectionRepository.findbyId(2l))
                .setDatadecadastro(LocalDateTime.now())
                .setDescricao("Aparelho celular Apple");
        
        save(celular);
        
    }

    public static List<Produto> findAll(){
        return produtos;
    }

    public static Produto save(Produto produto) {
    boolean existe = produtos.stream()
            .anyMatch(p -> p.getNome().equalsIgnoreCase(produto.getNome()));

    if (existe) {
        JOptionPane.showMessageDialog(null, "Este produto já está listado!");
        return null;
    }

    produto.setId((long) produtos.size() + 1);
    produtos.add(produto);
    return produto;
}
     public static List<Produto> findbyCategoria(Categoria categoria) {
    return produtos.stream().filter(p->p.getCategoria().equals(categoria)).toList();    
     }
     
     public static Produto findbyId(Long id) {
        return produtos.stream()
            .filter(c -> c.getId().equals(id))
            .findFirst()
            .orElse(null);
    }
    }


