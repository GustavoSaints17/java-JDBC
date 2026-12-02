import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Conexao {
    private static final String URL = "jdbc:postgresql://aws-0-us-west-2.pooler.supabase.com:5432/postgres?user=postgres.lfevoqctopxbrutysyph&password=[YOUR-DATABASE-PASSWORD]";
    private static final String USUARIO = System.getenv("postgres.lfevoqctopxbrutysyph");
    private static final String SENHA = System.getenv("aulabarra26");
    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}