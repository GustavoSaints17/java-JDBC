import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public int inserir(Produto p) throws SQLException {
        String sql = "INSERT INTO produto (nome, preco) VALUES (?, ?)";
        try (Connection c = Conexao.getConexao();
             PreparedStatement st = c.prepareStatement(sql)) {
            st.setString(1, p.getNome());
            st.setBigDecimal(2, p.getPreco());
            return st.executeUpdate();
        }
    }

    public List<Produto> listar() throws SQLException {
        String sql = "SELECT id, nome, preco FROM produto";
        List<Produto> lista = new ArrayList<>();
        try (Connection c = Conexao.getConexao();
             PreparedStatement st = c.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setPreco(rs.getBigDecimal("preco"));
                lista.add(p);
            }
        }
        return lista;
    }

    public int atualizar(Produto p) throws SQLException {
        String sql = "UPDATE produto SET nome = ?, preco = ? WHERE id = ?";
        try (Connection c = Conexao.getConexao();
             PreparedStatement st = c.prepareStatement(sql)) {
            st.setString(1, p.getNome());
            st.setBigDecimal(2, p.getPreco());
            st.setInt(3, p.getId());
            return st.executeUpdate();
        }
    }

    public int deletar(int id) throws SQLException {
        String sql = "DELETE FROM produto WHERE id = ?";
        try (Connection c = Conexao.getConexao();
             PreparedStatement st = c.prepareStatement(sql)) {
            st.setInt(1, id);
            return st.executeUpdate();
        }
    }
}