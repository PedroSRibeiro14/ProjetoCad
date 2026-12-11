package realprojfiap.Repositório;

import java.util.List;
import java.util.Vector;
import javax.swing.JOptionPane;
import realprojfiap.Model.Categoria;
import realprojfiap.Model.Produto;

 public class CategoriaCollectionRepository {
 private static final List<Categoria> categorias;
    
    static { 
        categorias = new Vector<>();
        
        Categoria Eletronicos = new Categoria(1l, "Eletrônicos");
        Categoria Celulares = new Categoria(2l, "Celulares");
        Categoria Livros = new Categoria(3l, "Livros");
        categorias.add(Eletronicos);
        categorias.add(Celulares);
        categorias.add(Livros);
    }
    
    public static List<Categoria> findAll(){
        return categorias;
    }
    
    public static Categoria findbyId(Long id){
        return categorias.stream()
            .filter(c->c.getId().equals(id))
            .findFirst()
            .orElse(null);
    }
    
    public static List<Categoria> findbyNome(String Nome){
        return categorias.stream()
                .filter(c->c.getNome().equalsIgnoreCase(Nome))
                .toList();
    }
    public static Categoria save(Categoria categoria){
        if(!categorias.contains(categoria)){
        categoria.setId((long) categorias.size() + 1);
        categorias.add(categoria);
        } else{
        JOptionPane.showMessageDialog(null, "Esta categoria já esta listada!");}
          return categoria;
    }

 }
             
