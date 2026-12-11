
package realprojfiap.View;

public enum Opções {
   
    CADASTRAR_CATEGORIA(1, "Cadastrar Categoria"),
    CADASTRAR_PRODUTO(2, "Cadastrar Produto"),
    ALTERAR_PRODUTO(3, "Alterar Produto"),
    CONSULTAR_PRODUTO_POR_ID(4,"Consultar Produto por Id"),
    CONSULTAR_PRODUTO_POR_CATEGORIA(5, "Consultar Produto por Categoria" ),
    ENCERRAR_SISTEMA(6, "Encerrar Sistema");
    
    private int Id;
    private String Nome;

    private Opções(int Id, String Nome) {
        this.Id = Id;
        this.Nome = Nome;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }
    
    
}
