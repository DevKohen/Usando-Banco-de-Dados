package view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import SQL.CriarTabelas;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class MenuPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CriarTabelas.criar();
					MenuPrincipal frame = new MenuPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuPrincipal() {
		setBackground(new Color(102, 51, 0));
		setFont(new Font("Bodoni MT", Font.BOLD, 17));
		setTitle("Menu Principal");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 300, 370);
		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton CadastrarUsuario = new JButton("Cadastrar Usuário");
		CadastrarUsuario.setForeground(new Color(255, 255, 255));
		CadastrarUsuario.setBackground(new Color(51, 153, 204));
		CadastrarUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new CadastroUsuario();
				
			}
		});
		CadastrarUsuario.setBounds(75, 70, 149, 23);
		contentPane.add(CadastrarUsuario);
		
		JButton CadastrarProduto = new JButton("Cadastarar Produto");
		CadastrarProduto.setForeground(new Color(255, 255, 255));
		CadastrarProduto.setBackground(new Color(51, 153, 102));
		CadastrarProduto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		CadastrarProduto.setBounds(75, 119, 149, 23);
		contentPane.add(CadastrarProduto);
		
		JButton ListarUsuario = new JButton("Listar Usuário");
		ListarUsuario.setForeground(new Color(255, 255, 255));
		ListarUsuario.setBackground(new Color(51, 153, 204));
		ListarUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new ListarUsuarios();
			}
		});
		ListarUsuario.setBounds(75, 169, 149, 23);
		contentPane.add(ListarUsuario);
		
		JButton ListarProduto = new JButton("Listar Produto");
		ListarProduto.setForeground(new Color(255, 255, 255));
		ListarProduto.setBackground(new Color(51, 153, 102));
		ListarProduto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		ListarProduto.setBounds(75, 219, 149, 23);
		contentPane.add(ListarProduto);
	}
}
