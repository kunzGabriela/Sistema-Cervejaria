package Cervejaria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

import javax.swing.JOptionPane;

public class UsuarioDAO {
	private Connection conexao;

	public UsuarioDAO() {
		this.conexao = Conexao.getConexao();
	}

	public void Adicionar(Usuario usuario) {
		String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?,?,?)";
		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setString(1, usuario.getNome());
			stmt.setString(2, usuario.getEmail());
			stmt.setString(3, usuario.getSenha());

			boolean resultado = stmt.execute();
			if (!resultado) {
				JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!");
			} else {
				JOptionPane.showMessageDialog(null, "Erro ao cadastrar!");
			}
			stmt.close();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public boolean validarLogin(String email, String senha) {
		String sql = "SELECT senha FROM usuario WHERE email = ?";
		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, email);
			ResultSet rs = stmt.executeQuery();
			boolean valido = false;
			if (rs.next()) {
				String senhaBD = rs.getString("senha");
				valido = senhaBD.equals(senha);
			}
			rs.close();
			stmt.close();
			return valido;

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao verificar login: " + e.getMessage());
		}
		return false;
	}

	public boolean usuarioExiste(Usuario usuario) {
		String sql = "SELECT email FROM usuario WHERE email = ?";
		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, usuario.getEmail());
			ResultSet rs = stmt.executeQuery();
			boolean existe = rs.next();
			rs.close();
			stmt.close();
			return existe;
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Erro ao verificar usuário: " + e.getMessage());
			return false;
		}
	}

	public Usuario buscarPorEmail(String email) {
		String sql = "SELECT * FROM usuario WHERE email = ?";
		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, email);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				Usuario user = new Usuario();
				user.setId(rs.getInt("id"));
				user.setNome(rs.getString("nome"));
				user.setEmail(rs.getString("email"));
				user.setSenha(rs.getString("senha"));

				rs.close();
				stmt.close();
				return user;
			}
			rs.close();
			stmt.close();
			return null;
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao buscar usuário: " + e.getMessage());
			return null;
		}
	}

	public boolean atualizar(Usuario usuario) {
		String sql = "UPDATE usuario SET nome = ?, email = ?, senha = ? WHERE id = ?";
		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, usuario.getNome());
			stmt.setString(2, usuario.getEmail());
			stmt.setString(3, usuario.getSenha());
			stmt.setInt(4, usuario.getId());

			int linhas = stmt.executeUpdate();
			stmt.close();

			return linhas > 0;
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao atualizar usuário: " + e.getMessage());
			return false;
		}
	}

	public LinkedList<Usuario> listarTodos() {
		LinkedList<Usuario> lista = new LinkedList<Usuario>();
		String sql = "SELECT * FROM usuario ORDER BY nome";

		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Usuario u = new Usuario();
				u.setId(rs.getInt("id"));
				u.setNome(rs.getString("nome"));
				u.setEmail(rs.getString("email"));
				u.setSenha(rs.getString("senha"));
				lista.add(u);
			}
			rs.close();
			stmt.close();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao listar usuários: " + e.getMessage());
		}
		return lista;
	}
}
