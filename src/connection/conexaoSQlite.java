package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

//https://github.com/xerial/sqlite-jdbc/releases

public class conexaoSQlite {
	public class ConexaoSQlite {
		private static final String URL = "jdbc:sqlite:database/meubanco.db";
		public static Connection conectar() throws SQLException {
			Connection conn = DriverManager.getConnection(URL);
			try (Statement stmt = conn.createStatement()) {
				stmt.execute("PRAGMA foreign_keys = ON; ");

			}
			return conn;
		}
	}

}
