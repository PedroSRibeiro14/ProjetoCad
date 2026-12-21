package realprojfiap.Repositório;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import realprojfiap.Conexao.ConnectionFactory;
import realprojfiap.Model.Categoria;

/**
 * Antes: guardava as categorias numa lista (Vector) na memória.
 * Agora: lê e grava na tabela Categoria do SQL Server.
 * Os nomes dos métodos continuam iguais, então o resto do programa nem percebe a troca.
 */
public class CategoriaCollectionRepository {

    // Transforma uma linha do banco (ResultSet) num objeto Categoria
    private static Categoria montar(ResultSet rs) throws SQLException {
        return new Categoria(rs.getLong("id"), rs.getString("nome"));
    }

    public static List<Categoria> findAll() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT id, nome FROM Categoria ORDER BY id";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(montar(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar categorias: " + e.getMessage(), e);
        }
        return lista;
    }

    public static Categoria findbyId(Long id) {
        String sql = "SELECT id, nome FROM Categoria WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);                       // troca o 1º "?" pelo id
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? montar(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar categoria: " + e.getMessage(), e);
        }
    }

    public static List<Categoria> findbyNome(String nome) {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT id, nome FROM Categoria WHERE nome = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montar(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar categoria: " + e.getMessage(), e);
        }
        return lista;
    }

    /** Salva a categoria. Devolve null se o nome já existir. */
    public static Categoria save(Categoria categoria) {
        if (!findbyNome(categoria.getNome()).isEmpty()) {
            JOptionPane.showMessageDialog(null, "Esta categoria já esta listada!");
            return null;
        }

        String sql = "INSERT INTO Categoria (nome) VALUES (?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, categoria.getNome());
            ps.executeUpdate();

            // Pega o id que o banco gerou (IDENTITY) e coloca no objeto
            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    categoria.setId(chaves.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar categoria: " + e.getMessage(), e);
        }
        return categoria;
    }
}
