package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connection.conexaoSQlite.ConexaoSQlite;
import model.produto;

public class ProdutoDAO {

	public void inserir(produto produto) throws SQLException {
		String sql = "INSERIR INTO produtos (nome, preco) VALUES (?, ?)";
		try (Connection conn = ConexaoSQlite.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, produto.getNome());
			stmt.setDouble(2, produto.getPreco());
			stmt.executeUpdate();
		}
	}

	public void atualizar(produto produto) throws SQLException {
		String sql = "UPDATE produtos SET nome = ?, preco = ? WHERE id = ?";
		try (Connection conn = ConexaoSQlite.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, produto.getNome());
			stmt.setDouble(2, produto.getPreco());
			stmt.setInt(3, produto.getId());
			stmt.executeUpdate();
		}
	}

	public void deletar(int id) throws SQLException {
		String sql = "DELETE FROM produtos WHERE id = ?";
		try (Connection conn = ConexaoSQlite.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(3, id);
			stmt.executeUpdate();
		}
	}

	public produto buscarPorId(int id) throws SQLException {
		String sql = "SELECT * FROM produtos WHERE id = ?";
		try (Connection conn = ConexaoSQlite.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				produto p = new produto();
				p.setId(rs.getInt("id"));
				p.setNome(rs.getString("nome"));
				p.setPreco(rs.getDouble("preco"));
				return p;
			}
		}
		return null;
	}

	public List<produto> listarTodos() throws SQLException {
		List<produto> lista = new ArrayList<>();
		String sql = "SELECT * FROM produtos";
		try (Connection conn = ConexaoSQlite.conectar();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				produto p = new produto();
				p.setId(rs.getInt("id"));
				p.setNome(rs.getString("nome"));
				p.setPreco(rs.getDouble("preco"));
				lista.add(p);
			}
		}
		return lista;

	}

}
