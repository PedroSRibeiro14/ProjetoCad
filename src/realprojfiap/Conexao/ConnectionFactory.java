package realprojfiap.Conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * "Fábrica" de conexões: é o único lugar que sabe ONDE está o banco.
 * Se um dia o servidor mudar, você só mexe aqui.
 */
public class ConnectionFactory {

    // localhost        -> o SQL Server está na sua máquina
    // 1433             -> porta padrão do SQL Server
    // databaseName     -> o banco que o script criou
    // integratedSecurity=true -> entra com o seu usuário do Windows (sem senha)
    // trustServerCertificate=true -> aceita o certificado local (igual ao "Confiar no certificado" do SSMS)
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=ProjetoCad;"
            + "integratedSecurity=true;"
            + "trustServerCertificate=true;";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
