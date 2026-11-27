import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String URL =
            "jdbc:postgresql://COLE-AQUI-O-HOST-DO-SESSION-POOLER:5432/postgres?sslmode=require";
    private static final String USUARIO = "postgres.lfevoqctopxbrutysyph";
    private static final String SENHA = "aulabarra26";

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}