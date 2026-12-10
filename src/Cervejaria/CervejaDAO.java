package Cervejaria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

import javax.swing.JOptionPane;

public class CervejaDAO {
	private Connection conexao;

	public CervejaDAO() {
		this.conexao = Conexao.getConexao();
	}

	public boolean adicionar(Cerveja cerveja) {
		String sql = "INSERT INTO cerveja (nome, estilo, teor_alcoolico, ibu, pais, "
				+ "fabricante, data_degustacao, local_degustacao, avaliacao, comentarios, foto, usuario_id) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setString(1, cerveja.getNome());
			stmt.setString(2, cerveja.getEstilo());
			stmt.setDouble(3, cerveja.getTeor_alcoolico());
			stmt.setInt(4, cerveja.getIbu());
			stmt.setString(5, cerveja.getPais());
			stmt.setString(6, cerveja.getFabricante());
			stmt.setDate(7, cerveja.getData_decustacao());
			stmt.setString(8, cerveja.getLocal_decustacao());
			stmt.setDouble(9, cerveja.getNota());
			stmt.setString(10, cerveja.getComentarios());
			stmt.setBytes(11, cerveja.getFoto());
			stmt.setInt(12, cerveja.getUsuario_id());

			stmt.executeUpdate();
			stmt.close();
			return true;
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao adicionar cerveja: " + e.getMessage());
			e.printStackTrace();
			return false;
		}
	}

	public LinkedList<String> listarEstilosUsuarios(int usuarioId) {
		String sql = "SELECT DISTINCT estilo FROM cerveja WHERE usuario_id = ? AND estilo IS NOT NULL ORDER BY estilo";
		LinkedList<String> estilos = new LinkedList<>();
		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setInt(1, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				estilos.add(rs.getString("estilo"));
			}
			rs.close();
			stmt.close();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao buscar estilos: " + e.getMessage());
		}
		return estilos;
	}

	public Cerveja buscarPorId(int id, int usuarioId) {
		String sql = "SELECT * FROM cerveja WHERE id = ? AND usuario_id = ?";
		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setInt(1, id);
			stmt.setInt(2, usuarioId);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				Cerveja c = new Cerveja();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setEstilo(rs.getString("estilo"));
				c.setTeor_alcoolico(rs.getDouble("teor_alcoolico"));
				c.setIbu(rs.getInt("ibu"));
				c.setPais(rs.getString("pais"));
				c.setFabricante(rs.getString("fabricante"));
				c.setData_decustacao(rs.getDate("data_degustacao"));
				c.setLocal_decustacao(rs.getString("local_degustacao"));
				c.setNota(rs.getDouble("Avaliacao"));
				c.setComentarios(rs.getString("comentarios"));
				c.setFoto(rs.getBytes("foto"));
				c.setUsuario_id(rs.getInt("usuario_id"));

				rs.close();
				stmt.close();
				return c;
			}
			rs.close();
			stmt.close();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao buscar cerveja: " + e.getMessage());
		}
		return null;
	}

	public LinkedList<Cerveja> listar(int usuarioId) {
		LinkedList<Cerveja> lista = new LinkedList<>();
		String sql = "SELECT * FROM cerveja WHERE usuario_id = ?";

		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setInt(1, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cerveja c = new Cerveja();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setEstilo(rs.getString("estilo"));
				c.setTeor_alcoolico(rs.getDouble("teor_alcoolico"));
				c.setIbu(rs.getInt("ibu"));
				c.setPais(rs.getString("pais"));
				c.setFabricante(rs.getString("fabricante"));
				c.setData_decustacao(rs.getDate("data_degustacao"));
				c.setLocal_decustacao(rs.getString("local_degustacao"));
				c.setNota(rs.getDouble("avaliacao"));
				c.setComentarios(rs.getString("comentarios"));
				c.setFoto(rs.getBytes("foto"));
				c.setUsuario_id(rs.getInt("usuario_id"));
				lista.add(c);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao listar cervejas: " + e.getMessage());
		}
		return lista;
	}

	public LinkedList<Cerveja> listarPorEstilo(String estilo, int usuarioId) {
		LinkedList<Cerveja> lista = new LinkedList<>();
		String sql = "SELECT * FROM cerveja WHERE estilo LIKE ? AND usuario_id = ?";

		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setString(1, "%" + estilo + "%");
			stmt.setInt(2, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cerveja c = new Cerveja();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setEstilo(rs.getString("estilo"));
				c.setTeor_alcoolico(rs.getDouble("teor_alcoolico"));
				c.setIbu(rs.getInt("ibu"));
				c.setPais(rs.getString("pais"));
				c.setFabricante(rs.getString("fabricante"));
				c.setData_decustacao(rs.getDate("data_degustacao"));
				c.setLocal_decustacao(rs.getString("local_degustacao"));
				c.setNota(rs.getDouble("avaliacao"));
				c.setComentarios(rs.getString("comentarios"));
				c.setFoto(rs.getBytes("foto"));
				c.setUsuario_id(rs.getInt("usuario_id"));
				lista.add(c);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao filtrar por estilo: " + e.getMessage());
		}
		return lista;
	}

	public LinkedList<Cerveja> listarPorNota(double nota, int usuarioId) {
		LinkedList<Cerveja> lista = new LinkedList<>();
		String sql = "SELECT * FROM cerveja WHERE avaliacao = ?  AND usuario_id = ?";

		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setDouble(1, nota);
			stmt.setInt(2, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cerveja c = new Cerveja();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setEstilo(rs.getString("estilo"));
				c.setTeor_alcoolico(rs.getDouble("teor_alcoolico"));
				c.setIbu(rs.getInt("ibu"));
				c.setPais(rs.getString("pais"));
				c.setFabricante(rs.getString("fabricante"));
				c.setData_decustacao(rs.getDate("data_degustacao"));
				c.setLocal_decustacao(rs.getString("local_degustacao"));
				c.setNota(rs.getDouble("avaliacao"));
				c.setComentarios(rs.getString("comentarios"));
				c.setFoto(rs.getBytes("foto"));
				c.setUsuario_id(rs.getInt("usuario_id"));
				lista.add(c);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao filtrar por nota: " + e.getMessage());
		}
		return lista;
	}

	public LinkedList<Cerveja> listarPorData(String data, int usuarioId) {
		LinkedList<Cerveja> lista = new LinkedList<>();
		String sql = "SELECT * FROM cerveja WHERE data_degustacao = ? AND usuario_id = ?";

		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setString(1, data);
			stmt.setInt(2, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cerveja c = new Cerveja();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setEstilo(rs.getString("estilo"));
				c.setTeor_alcoolico(rs.getDouble("teor_alcoolico"));
				c.setIbu(rs.getInt("ibu"));
				c.setPais(rs.getString("pais"));
				c.setFabricante(rs.getString("fabricante"));
				c.setData_decustacao(rs.getDate("data_degustacao"));
				c.setLocal_decustacao(rs.getString("local_degustacao"));
				c.setNota(rs.getDouble("avaliacao"));
				c.setComentarios(rs.getString("comentarios"));
				c.setFoto(rs.getBytes("foto"));
				c.setUsuario_id(rs.getInt("usuario_id"));
				lista.add(c);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao filtrar por data: " + e.getMessage());
		}
		return lista;
	}

	public LinkedList<Cerveja> listarOrdenado(String campo, int usuarioId) {
		LinkedList<Cerveja> lista = new LinkedList<>();
		if (!campo.equals("nome") && !campo.equals("avaliacao") && !campo.equals("pais")) {
			return lista;
		}
		String sql = "SELECT * FROM cerveja WHERE usuario_id = ? ORDER BY " + campo;

		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setInt(1, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cerveja c = new Cerveja();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setEstilo(rs.getString("estilo"));
				c.setTeor_alcoolico(rs.getDouble("teor_alcoolico"));
				c.setIbu(rs.getInt("ibu"));
				c.setPais(rs.getString("pais"));
				c.setFabricante(rs.getString("fabricante"));
				c.setData_decustacao(rs.getDate("data_degustacao"));
				c.setLocal_decustacao(rs.getString("local_degustacao"));
				c.setNota(rs.getDouble("avaliacao"));
				c.setComentarios(rs.getString("comentarios"));
				c.setFoto(rs.getBytes("foto"));
				c.setUsuario_id(rs.getInt("usuario_id"));
				lista.add(c);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao ordenar cervejas: " + e.getMessage());
		}
		return lista;
	}

	public void alterar(Cerveja cerveja) {
		String sql = "UPDATE cerveja SET nome = ?, estilo = ?, teor_alcoolico = ?, "
				+ "ibu = ?, pais = ?, fabricante = ?, data_degustacao = ?, "
				+ "local_degustacao = ?, avaliacao = ?, comentarios = ?, foto = ? " + "WHERE id = ? AND usuario_id = ?";

		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setString(1, cerveja.getNome());
			stmt.setString(2, cerveja.getEstilo());
			stmt.setDouble(3, cerveja.getTeor_alcoolico());
			stmt.setInt(4, cerveja.getIbu());
			stmt.setString(5, cerveja.getPais());
			stmt.setString(6, cerveja.getFabricante());
			stmt.setDate(7, cerveja.getData_decustacao());
			stmt.setString(8, cerveja.getLocal_decustacao());
			stmt.setDouble(9, cerveja.getNota());
			stmt.setString(10, cerveja.getComentarios());
			stmt.setBytes(11, cerveja.getFoto());
			stmt.setInt(12, cerveja.getId());
			stmt.setInt(13, cerveja.getUsuario_id());

			stmt.executeUpdate();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao alterar cerveja: " + e.getMessage());
		}
	}

	public void remover(int id, int usuarioId) {
		String sql = "DELETE FROM cerveja WHERE id = ? AND usuario_id = ?";

		try {
			PreparedStatement stmt = this.conexao.prepareStatement(sql);
			stmt.setInt(1, id);
			stmt.setInt(2, usuarioId);
			stmt.executeUpdate();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao remover cerveja: " + e.getMessage());
		}
	}

	public LinkedList<EstatisticaTipo> mediaPorTipo(int usuarioId) {
		LinkedList<EstatisticaTipo> lista = new LinkedList<>();
		String sql = "SELECT estilo, AVG(avaliacao) AS media " + "FROM cerveja WHERE usuario_id = ? "
				+ "GROUP BY estilo ORDER BY estilo";

		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				EstatisticaTipo e = new EstatisticaTipo();
				e.setTipo(rs.getString("estilo"));
				e.setMedia(rs.getDouble("media"));
				lista.add(e);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao calcular médias: " + e.getMessage());
		}
		return lista;
	}

	public LinkedList<Cerveja> rankingFavoritas(int usuarioId) {
		LinkedList<Cerveja> lista = new LinkedList<>();
		String sql = "SELECT id, nome, avaliacao FROM cerveja WHERE usuario_id = ? ORDER BY avaliacao DESC LIMIT 10";

		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cerveja c = new Cerveja();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setNota(rs.getDouble("avaliacao"));
				lista.add(c);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao gerar ranking: " + e.getMessage());
		}
		return lista;
	}

	public LinkedList<EstatisticaMes> quantidadePorMes(int usuarioId) {
		LinkedList<EstatisticaMes> lista = new LinkedList<>();
		String sql = "SELECT DATE_FORMAT(data_degustacao, '%Y-%m') AS periodo, " + "COUNT(*) AS quantidade "
				+ "FROM cerveja " + "WHERE usuario_id = ? " + "GROUP BY YEAR(data_degustacao), MONTH(data_degustacao) "
				+ "ORDER BY YEAR(data_degustacao), MONTH(data_degustacao)";

		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, usuarioId);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				EstatisticaMes m = new EstatisticaMes();
				m.setMes(rs.getString("periodo"));
				m.setQuantidade(rs.getInt("quantidade"));
				lista.add(m);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao contar degustações: " + e.getMessage());
		}
		return lista;
	}

	public LinkedList<Cerveja> buscarHistorico(String nome, int usuarioId) {
		LinkedList<Cerveja> lista = new LinkedList<Cerveja>();
		String sql = "SELECT * FROM cerveja WHERE usuario_id = ? AND nome LIKE ? ORDER BY data_degustacao DESC";

		try {
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, usuarioId);
			stmt.setString(2, "%" + nome + "%");
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cerveja c = new Cerveja();
				c.setId(rs.getInt("id"));
				c.setNome(rs.getString("nome"));
				c.setData_decustacao(rs.getDate("data_degustacao"));
				c.setNota(rs.getDouble("avaliacao"));
				c.setComentarios(rs.getString("comentarios"));
				lista.add(c);
			}
			rs.close();
			stmt.close();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao buscar histórico: " + e.getMessage());
		}
		return lista;
	}
}
