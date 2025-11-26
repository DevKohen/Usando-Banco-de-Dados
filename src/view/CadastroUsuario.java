package view;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import DAO.UsuarioDAO;
import model.usuario;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
public class CadastroUsuario extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField campoNome;
	private JTextField campoEmail;

	public CadastroUsuario() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 350, 258);
		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nome:");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBackground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel.setBounds(35, 68, 46, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setForeground(new Color(255, 255, 255));
		lblEmail.setBackground(Color.WHITE);
		lblEmail.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblEmail.setBounds(35, 102, 46, 14);
		contentPane.add(lblEmail);
		
		campoNome = new JTextField();
		campoNome.setBounds(116, 67, 182, 20);
		contentPane.add(campoNome);
		campoNome.setColumns(10);
		
		campoEmail = new JTextField();
		campoEmail.setColumns(10);
		campoEmail.setBounds(116, 101, 182, 20);
		contentPane.add(campoEmail);
		
		JButton botaoSalvar = new JButton("Salvar");
		botaoSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = campoNome.getText();
				String email = campoEmail.getText();
			
				if (nome.isEmpty() || email.isEmpty()) {
					JOptionPane.showMessageDialog(botaoSalvar,"Preencha todos os campos");
				return;
				}	
			usuario usuario = new usuario();
			usuario.setNome(nome);
			usuario.setEmail(email);
			try  {
				UsuarioDAO usuarioDAO = new UsuarioDAO();
				
				usuarioDAO.inserir(usuario);
				JOptionPane.showMessageDialog(botaoSalvar, "Usuario salvo com sucesso!");
				campoNome.setText("");
				campoEmail.setText("");
			}catch (SQLException e1) {
				JOptionPane.showMessageDialog(botaoSalvar, "Erro ao salvar: " + e1.getMessage());
				
			}
			
			}
		});
		
		
		botaoSalvar.setForeground(new Color(255, 255, 255));
		botaoSalvar.setBackground(new Color(51, 153, 204));
		botaoSalvar.setBounds(128, 155, 89, 23);
		contentPane.add(botaoSalvar);
		setLocationRelativeTo(null);
		setVisible(true);
	}
}
