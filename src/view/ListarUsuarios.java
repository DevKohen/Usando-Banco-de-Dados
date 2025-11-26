package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import DAO.UsuarioDAO;
import model.usuario;

import java.sql.SQLException;
import java.util.List;


public class ListarUsuarios extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tabela;
	private DefaultTableModel modelo;
	private UsuarioDAO usuarioDAO;

	/**
	 * Launch the application.
	 */

	/**
	 * Create the frame.
	 */
	public ListarUsuarios() {
		usuarioDAO = new UsuarioDAO();

		setTitle("Listar Usuários");
		setSize(400, 300);
		getContentPane().setLayout(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		String[] colunas = { "ID", "NOME", "Email" };
		modelo = new DefaultTableModel(colunas, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // impede edição direta na tabela
			}
		};
		tabela = new JTable(modelo);
		tabela.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				if (e.getClickCount() == 2 && tabela.getSelectedRow() != -1) {
					EditarUsuario();
				}
			}

		});

		JScrollPane scroll = new JScrollPane(tabela);
		scroll.setBounds(10, 10, 360, 150);
		getContentPane().add(scroll);

		JButton btnEditar = new JButton("Editar");
		btnEditar.setBounds(50, 180, 100, 25);
		getContentPane().add(btnEditar);

		JButton btnExcluir = new JButton("Excluir");
		btnExcluir.setBounds(200, 180, 100, 25);
		getContentPane().add(btnExcluir);

		CarregarUsuarios();

		btnEditar.addActionListener(e -> EditarUsuario());
		btnExcluir.addActionListener(e -> ExcluirUsuario());

		setLocationRelativeTo(null);// centralizar janela
		setVisible(true);

	}

	private void CarregarUsuarios() {
		modelo.setRowCount(0);
		try {
			List<usuario> usuarios = usuarioDAO.listarTodos();
			for (usuario u : usuarios) {
				modelo.addRow(new Object[] { u.getId(), u.getNome(), u.getEmail() });
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erro ao carregar usúarios: " + e.getMessage());
		}
	}

	private void EditarUsuario() {
		int row = tabela.getSelectedRow();
		if (row >= 0) {
			int id = (int) modelo.getValueAt(row, 0);
			String nomeAtual = (String) modelo.getValueAt(row, 1);
			String emailAtual = (String) modelo.getValueAt(row, 2);

			// Campo pré-preenchidos
			JTextField campoNome = new JTextField(nomeAtual, 20);
			JTextField campoEmail = new JTextField(emailAtual, 20);

			JPanel panel = new JPanel();
			panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
			panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding nas Bordas

			// Nome
			JPanel nomePanel = new JPanel(new java.awt.BorderLayout());
			nomePanel.add(new JLabel("Nome: "), java.awt.BorderLayout.NORTH);
			nomePanel.add(campoNome, java.awt.BorderLayout.CENTER);
			panel.add(nomePanel);
			panel.add(Box.createVerticalStrut(10));// Espaçamentos entre os campos

			// Email
			JPanel emailPanel = new JPanel(new java.awt.BorderLayout());
			emailPanel.add(new JLabel("Email: "), java.awt.BorderLayout.NORTH);
			emailPanel.add(campoEmail, java.awt.BorderLayout.CENTER);
			panel.add(emailPanel);

			int result = JOptionPane.showConfirmDialog(this, panel, "Editar Usúario", JOptionPane.OK_CANCEL_OPTION,
					JOptionPane.PLAIN_MESSAGE);

			if (result == JOptionPane.OK_OPTION) {
				String nomeNovo = campoNome.getText();
				String emailNovo = campoEmail.getText();

				if (nomeNovo != null && emailNovo != null && !nomeNovo.trim().isEmpty() && !emailNovo.trim().isEmpty()) {
					try {
						usuario u = new usuario();
						u.setId(id);
						u.setNome(nomeNovo);
						u.setEmail(emailNovo);

						usuarioDAO.atualizar(u);
						CarregarUsuarios();
						JOptionPane.showMessageDialog(this, "Usuario atualizado com sucesso!");
					} catch (SQLException e) {
						JOptionPane.showMessageDialog(this, "Erro ao editar: " + e.getMessage());
					}
				} else {
					JOptionPane.showMessageDialog(this, "Nome e Email não podem estar vazios.");
				}
			} else {
				JOptionPane.showMessageDialog(this, "Selecione um usuário para editar.");
			}
		}
	}

	private void ExcluirUsuario() {
		int row = tabela.getSelectedRow();
		if (row >= 0) {
			int id = (int) modelo.getValueAt(row, 0);
			int confirm = JOptionPane.showConfirmDialog(this, "Confirmar exclusão?", "Excluir",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				try {
					usuarioDAO.deletar(id);
					CarregarUsuarios();
				} catch (SQLException e) {
					JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage());
				}
			}
		}
	}
}