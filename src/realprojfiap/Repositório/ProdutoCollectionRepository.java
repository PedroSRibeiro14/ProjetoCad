package realprojfiap.Repositório;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import realprojfiap.Conexao.ConnectionFactory;
import realprojfiap.Model.Categoria;
import realprojfiap.Model.Produto;

/**
 * Antes: lista de produtos na memória (sumia ao fechar o programa).
 * Agora: tabela Produto do SQL Server.
 */
public class ProdutoCollectionRepository {

    // JOIN: junta Produto com Categoria pra já trazer o nome da categoria junto
    private static final String SELECT_BASE =
            "SELECT p.id, p.nome, p.descricao, p.preco, p.data_cadastro, "
            + "       c.id AS cat_id, c.nome AS cat_nome "
            + "FROM Produto p JOIN Categoria c ON c.id = p.categoria_id ";

    // Transforma uma linha do banco num objeto Produto (com a Categoria dentro)
    private static Produto montar(ResultSet rs) throws SQLException {
        Categoria categoria = new Categoria(rs.getLong("cat_id"), rs.getString("cat_nome"));
        return new Produto()
                .setId(rs.getLong("id"))
                .setNome(rs.getString("nome"))
                .setDescricao(rs.getString("descricao"))
                .setPreco(rs.getBigDecimal("preco"))
                .setDatadecadastro(rs.getTimestamp("data_cadastro").toLocalDateTime())
                .setCategoria(categoria);
    }

    // Roda um SELECT e devolve a lista de produtos (usado por vários métodos)
    private static List<Produto> buscar(String sql, Object... parametros) {
        List<Produto> lista = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 0; i < parametros.length; i++) {
                ps.setObject(i + 1, parametros[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montar(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produtos: " + e.getMessage(), e);
        }
        return lista;
    }

    public static List<Produto> findAll() {
        return buscar(SELECT_BASE + "ORDER BY p.id");
    }

    public static Produto findbyId(Long id) {
        List<Produto> lista = buscar(SELECT_BASE + "WHERE p.id = ?", id);
        return lista.isEmpty() ? null : lista.get(0);
    }

    public static List<Produto> findbyCategoria(Categoria categoria) {
        return buscar(SELECT_BASE + "WHERE c.id = ? ORDER BY p.id", categoria.getId());
    }

    // Já existe OUTRO produto com esse nome? (ignora o próprio produto ao alterar)
    private static boolean nomeEmUso(Produto produto) {
        long id = produto.getId() == null ? 0 : produto.getId();
        return !buscar(SELECT_BASE + "WHERE p.nome = ? AND p.id <> ?", produto.getNome(), id).isEmpty();
    }

    /** Cadastra um produto novo. Devolve null se o nome já existir. */
    public static Produto save(Produto produto) {
        if (nomeEmUso(produto)) {
            JOptionPane.showMessageDialog(null, "Este produto já está listado!");
            return null;
        }
        if (produto.getDatadecadastro() == null) {
            produto.setDatadecadastro(LocalDateTime.now());
        }

        String sql = "INSERT INTO Produto (nome, descricao, preco, data_cadastro, categoria_id) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, produto.getNome());
            ps.setString(2, produto.getDescricao());
            ps.setBigDecimal(3, produto.getPreco());
            ps.setTimestamp(4, Timestamp.valueOf(produto.getDatadecadastro()));
            ps.setLong(5, produto.getCategoria().getId());
            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    produto.setId(chaves.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar produto: " + e.getMessage(), e);
        }
        return produto;
    }

    /** Altera um produto que já existe. Devolve null se o novo nome já estiver em uso. */
    public static Produto update(Produto produto) {
        if (nomeEmUso(produto)) {
            JOptionPane.showMessageDialog(null, "Este produto já está listado!");
            return null;
        }

        String sql = "UPDATE Produto SET nome = ?, descricao = ?, preco = ?, categoria_id = ? "
                   + "WHERE id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, produto.getNome());
            ps.setString(2, produto.getDescricao());
            ps.setBigDecimal(3, produto.getPreco());
            ps.setLong(4, produto.getCategoria().getId());
            ps.setLong(5, produto.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar produto: " + e.getMessage(), e);
        }
        return produto;
    }
}
