package SQL;

public class SQLs {

	public static final
	String CRIAR_TABELA_USUARIOS =
	"CREATE TABLE IF NOT EXISTS usuarios ("
	+ "id INTEGER PRIMARY KEY AUTOINCREMENT,"
	+ "NOME text not null,"
	+ "email TEXT NOT NULL);";
	
	public static final
	String CRIAR_TABELA_PRODUTOS =
	"CREATE TABLE IF NOT EXISTS produtos ("
	+"id INTEGER PRIMARY KEY AUTOINCREMENT,"
	+"nome 	TEXT NOT NULL,"
	+ "preco REAL NOT NULL);";
}
