package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connection.conexaoSQlite.ConexaoSQlite;
import model.usuario;

public class UsuarioDAO {

	public void inserir(usuario usuario) throws SQLException {
		String sql = "INSERT INTO usuarios " + "(nome, email) VALUES (?, ? )";
		try (Connection conn = ConexaoSQlite.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, usuario.getNome());
			stmt.setString(2, usuario.getEmail());
			stmt.executeUpdate();
		}
	}

	public void atualizar(usuario usuario) throws SQLException {
		String sql = "Update usuarios " + "SET nome = ?, email = ? WHERE id = ?";
		try (Connection conn = ConexaoSQlite.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, usuario.getNome());
			stmt.setString(1, usuario.getEmail());
			stmt.setInt(1, usuario.getId());
			stmt.executeUpdate();
		}
	}

	public void deletar(int id) throws SQLException {
		String sql = "DELETE FROM usuarios WHERE id = ?";
		try (Connection conn = ConexaoSQlite.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);
			stmt.executeUpdate();

		}
	}

	public usuario buscarPorId(int id) throws SQLException {
		String sql = "SELECT * FROM usuarios WHERE id = ?";
		try (Connection conn = ConexaoSQlite.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				usuario u = new usuario();
				u.setId(rs.getInt("id"));
				u.setNome(rs.getString("nome"));
				u.setEmail(rs.getString("email"));
				return u;
			}
		}
		return null;
	}

	public List<usuario> listarTodos() throws SQLException {
		List<usuario> lista = new ArrayList<>();
		String sql = "SELECT * FROM usuarios";
		try (Connection conn = ConexaoSQlite.conectar();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				usuario u = new usuario();
				u.setId(rs.getInt("id"));
				u.setNome(rs.getString("nome"));
				u.setEmail(rs.getString("email"));
				lista.add(u);
			}
		}
		return lista;

	}
}