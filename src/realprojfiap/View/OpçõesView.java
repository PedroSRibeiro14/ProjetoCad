
package realprojfiap.View;

import javax.swing.JOptionPane;


public class OpçõesView {
    public static Opções select(){
    Opções ret;
        ret = (Opções) JOptionPane.showInputDialog(
                null,
                "Selecione uma opção",
                "Menu",
                JOptionPane.QUESTION_MESSAGE,
                null,
                Opções.values(),
                Opções.CADASTRAR_PRODUTO);
    return ret != null ? ret: Opções.ENCERRAR_SISTEMA;
}
}