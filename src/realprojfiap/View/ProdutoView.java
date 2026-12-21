package realprojfiap.View;

import java.math.BigDecimal;
import javax.swing.JOptionPane;
import realprojfiap.Model.Categoria;
import realprojfiap.Model.Produto;
import java.util.Optional;
import realprojfiap.Repositório.ProdutoCollectionRepository;

public class ProdutoView {
    
    public static Optional<Produto> form(Produto produto){
        
        Categoria categoria = Categoriaview.Select(produto.getCategoria());
        if (categoria == null) {
        return Optional.empty();}
        
        String nome = JOptionPane.showInputDialog(null, "Informe o nome do produto: ", produto.getNome());
        if (nome == null || nome.isBlank()) {
        return Optional.empty();
        }
        
        String descricao = JOptionPane.showInputDialog(null, "Informe a descrição do produto: ", produto.getDescricao());
        if (descricao == null || descricao.isBlank()) {
        return Optional.empty();
        }
        
        double preco = 0;
        do {
        String texto = JOptionPane.showInputDialog(null, "Informe o preço do produto: ", produto.getPreco());
        if (texto == null) {
            return Optional.empty();   // cancelou
        }
        try {
            preco = Double.parseDouble(texto.replace(",", "."));
        } catch (NumberFormatException e) {
            preco = 0;   // inválido, repete
        }
        } while (preco <= 0);

        produto.setCategoria(categoria);
        produto.setNome(nome);
        produto.setDescricao(descricao);
        produto.setPreco(BigDecimal.valueOf(preco));
        return Optional.of(produto);
        
    } 
    public static void sucesso(Produto produto){
    JOptionPane.showMessageDialog(null, "Produto "+ produto.getNome() +" foi salvo com sucesso");
   }
    public static Produto Select (Produto produto){
    
        Produto ret;
        ret = (Produto) JOptionPane.showInputDialog(
                null,
                "Selecione uma Categoria",
                "Menu: ",
                JOptionPane.QUESTION_MESSAGE,
                null, 
                ProdutoCollectionRepository.findAll().toArray(),
                produto == null ? 1 : produto);
        return ret;
    
    }
    public static void update(Produto produto){
        // Agora grava a alteração no banco (antes só mudava o objeto na memória)
        form(produto).ifPresent(p -> {
            if (ProdutoCollectionRepository.update(p) != null) {
                sucesso(p);
                show(p);
            }
        });
    }

    public static void show(Produto produto) {
    System.out.println(produto); 
     String textoformatado = String.format(
            "Produto: %s%nDescrição: %s%nPreço: R$ %,.2f%nCategoria: %s",
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getCategoria());
    
    JOptionPane.showMessageDialog(null, textoformatado);
    }
    } 
   
