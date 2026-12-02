import java.math.BigDecimal;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoDAO();
        try {
            dao.inserir(new Produto("Mouse", new BigDecimal("89.90")));

            for (Produto p : dao.listar()) {
                System.out.println(p.getId() + " - " + p.getNome() + " - R$ " + p.getPreco());
            }

            Produto alterado = new Produto("Mouse sem fio", new BigDecimal("129.90"));
            alterado.setId(2); // troque pelo id que apareceu na listagem
            System.out.println("Atualizados: " + dao.atualizar(alterado));
            System.out.println("Apagados: " + dao.deletar(2));
        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
        }
    }
}