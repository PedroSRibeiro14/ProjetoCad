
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
        CategoriaCollectionRepository.save(categoria);
        view.sucesso(categoria);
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
        ProdutoView.update(produto);
    }

    private static void ConsultarProdutoporId() {
        Long Id = Long.valueOf(JOptionPane.showInputDialog("Informe o Id do produto: "));
        Produto produto = ProdutoCollectionRepository.findbyId(Id);
            if (produto == null) {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
            } else {
            ProdutoView.show(produto);
            }
    }
    
           
 
    private static void ConsultarProdutoporCategoria() {
    Categoria categoria = Categoriaview.Select(null);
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

    


