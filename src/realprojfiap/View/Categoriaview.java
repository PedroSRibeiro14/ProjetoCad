
package realprojfiap.View;

import java.util.Optional;
import realprojfiap.Model.Categoria;
import javax.swing.JOptionPane;
import realprojfiap.Repositório.CategoriaCollectionRepository;

public class Categoriaview {
    
    
    
    public static Categoria Select (Categoria categoria){
    
        Categoria ret;
        ret = (Categoria) JOptionPane.showInputDialog(
                null,
                "Selecione uma Categoria",
                "Menu: ",
                JOptionPane.QUESTION_MESSAGE,
                null, 
                CategoriaCollectionRepository.findAll().toArray(),
                categoria == null ? 1 : categoria);
        return ret;
    
    }
    
    public void sucesso(Categoria categoria){
    JOptionPane.showMessageDialog(null, "Categoria "+ categoria.getNome() +" foi salva com sucesso");
    }
    public static Optional<Categoria> form(Categoria categoria){
    String Nome = JOptionPane.showInputDialog(null,"Informe o nome da categoria: ");
    
     if (Nome == null || Nome.isBlank()) {
        return Optional.empty();   // caixa vazia: cancelou ou deixou em branco
    }

    if (categoria == null) {
        return Optional.of(new Categoria(Nome));   // caixa com a nova categoria
    }
    categoria.setNome(Nome);
    return Optional.of(categoria);  
    }
}
