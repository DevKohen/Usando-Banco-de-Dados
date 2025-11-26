package SQL;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import connection.conexaoSQlite.ConexaoSQlite;

public class CriarTabelas {

	public static void criar() {
		try (Connection conn = ConexaoSQlite.conectar(); Statement stmt = conn.createStatement()) {

			stmt.execute(SQLs.CRIAR_TABELA_USUARIOS);
			stmt.execute(SQLs.CRIAR_TABELA_PRODUTOS);

			System.out.println("Tabelas criadas com sucesso!");
		} catch (SQLException e) {
			System.out.println("Erro ao criar tabelas: " + e.getMessage());
		}

	}

}
