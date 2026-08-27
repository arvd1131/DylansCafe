package ProjectSources;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBC {
    private static final String URL ="jdbc:sqlserver://localhost\\SQLEXPRESS:1433;trustServerCertificate=true;databaseName=DylansCafee;user=arvd;password=1131";
    private static final String USER = "kaashiv";
    private static final String PASSWORD = "kaashiv";


    public static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}

