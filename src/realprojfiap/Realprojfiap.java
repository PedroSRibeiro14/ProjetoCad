
package realprojfiap;

import java.util.List;
import realprojfiap.View.ProdutoView;
import realprojfiap.View.Categoriaview;
import javax.swing.JOptionPane;
import realprojfiap.Model.Categoria;
import realprojfiap.Model.Produto;
import realprojfiap.Repositório.CategoriaCollectionRepository;
import realprojfiap.Repositório.ProdutoCollectionRepository;
import realprojfiap.View.Opções;
import realprojfiap.View.OpçõesView;

public class Realprojfiap {

    public static void main(String[] args) {
        
        Opções opções = null;
        
        do{
            opções = OpçõesView.select();
            switch (opções){
                case CADASTRAR_CATEGORIA -> CadastrarCategoria();
                case CADASTRAR_PRODUTO -> CadastrarProduto();
                case ALTERAR_PRODUTO -> AlterarProduto();
                case CONSULTAR_PRODUTO_POR_ID -> ConsultarProdutoporId();
                case CONSULTAR_PRODUTO_POR_CATEGORIA -> ConsultarProdutoporCategoria();
                case ENCERRAR_SISTEMA -> EncerrarSistema();
            
            }
        
        
        }while(opções != Opções.ENCERRAR_SISTEMA);       
    }

    private static void CadastrarCategoria() {
      Categoriaview view = new Categoriaview();
      Categoriaview.form(null).ifPresent(categoria -> {
        if (CategoriaCollectionRepository.save(categoria) != null) {   // null = já existia
            view.sucesso(categoria);
        }
    });
    }

    private static void CadastrarProduto() {
        ProdutoView.form(new Produto()).ifPresent(produto -> {
        Produto salvo = ProdutoCollectionRepository.save(produto);
        if (salvo != null) {
            ProdutoView.sucesso(salvo);
        }
    });
    }

    private static void AlterarProduto() {
        Produto produto = ProdutoView.Select(null);
        if (produto != null) {           // null = usuário clicou em Cancelar
            ProdutoView.update(produto);
        }
    }

    private static void ConsultarProdutoporId() {
        String texto = JOptionPane.showInputDialog("Informe o Id do produto: ");
        if (texto == null || !texto.trim().matches("\\d+")) {   // cancelou ou não digitou um número
            return;
        }
        Long Id = Long.valueOf(texto.trim());
        Produto produto = ProdutoCollectionRepository.findbyId(Id);
            if (produto == null) {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
            } else {
            ProdutoView.show(produto);
            }
    }
    
           
 
    private static void ConsultarProdutoporCategoria() {
    Categoria categoria = Categoriaview.Select(null);
    if (categoria == null) {
        return;
    }
    List<Produto> produtos = ProdutoCollectionRepository.findbyCategoria(categoria);
    
    if(produtos.isEmpty()){
    JOptionPane.showMessageDialog(null, "Não foram encontrados produtos nesta categoria. ");
    
    } else{
    produtos.forEach(ProdutoView::show);
    produtos.forEach(System.out::println);
    
    }
    }
    
    private static void EncerrarSistema() {
        System.exit(0);
    }
    }

    


