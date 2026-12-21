package realprojfiap.Conexao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Teste rápido: conecta no banco e lista as categorias.
 * No NetBeans: clique com o botão direito neste arquivo > Executar Arquivo (Shift+F6).
 */
public class TesteConexao {

    public static void main(String[] args) {
        // try-with-resources: fecha a conexão sozinho no final
        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, nome FROM Categoria ORDER BY id")) {

            System.out.println("Conectado ao banco!");
            while (rs.next()) {
                System.out.println(rs.getLong("id") + " - " + rs.getString("nome"));
            }

        } catch (Exception e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }
}
