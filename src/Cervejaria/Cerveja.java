package Cervejaria;

import java.sql.Date;

public class Cerveja {
	private int id;
	private String nome;
	private String estilo;
	private double teor_alcoolico;
	private int ibu;
	private String pais;
	private String fabricante;
	private Date data_decustacao;
	private String local_decustacao;
	private double nota;
	private String comentarios;
	private byte[] foto;
	private int usuario_id;
	
	public Cerveja() {}

	public Cerveja(int id, String nome, String estilo, double teor_alcoolico, int ibu, String pais, String fabricante,
			Date data_decustacao, String local_decustacao, double nota, String comentarios, byte[] foto, int usuario_id) {
		this.id = id;
		this.nome = nome;
		this.estilo = estilo;
		this.teor_alcoolico = teor_alcoolico;
		this.ibu = ibu;
		this.pais = pais;
		this.fabricante = fabricante;
		this.data_decustacao = data_decustacao;
		this.local_decustacao = local_decustacao;
		this.nota = nota;
		this.comentarios = comentarios;
		this.foto = foto;
		this.usuario_id = usuario_id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEstilo() {
		return estilo;
	}

	public void setEstilo(String estilo) {
		this.estilo = estilo;
	}

	public double getTeor_alcoolico() {
		return teor_alcoolico;
	}

	public void setTeor_alcoolico(double teor_alcoolico) {
		this.teor_alcoolico = teor_alcoolico;
	}

	public int getIbu() {
		return ibu;
	}

	public void setIbu(int ibu) {
		this.ibu = ibu;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getFabricante() {
		return fabricante;
	}

	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}

	public Date getData_decustacao() {
		return data_decustacao;
	}

	public void setData_decustacao(Date data_decustacao) {
		this.data_decustacao = data_decustacao;
	}

	public String getLocal_decustacao() {
		return local_decustacao;
	}

	public void setLocal_decustacao(String local_decustacao) {
		this.local_decustacao = local_decustacao;
	}

	public double getNota() {
		return nota;
	}

	public void setNota(double nota) {
		this.nota = nota;
	}

	public String getComentarios() {
		return comentarios;
	}

	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}

	public byte[] getFoto() {
		return foto;
	}

	public void setFoto(byte[] foto) {
		this.foto = foto;
	}

	public int getUsuario_id() {
		return usuario_id;
	}

	public void setUsuario_id(int usuario_id) {
		this.usuario_id = usuario_id;
	}	
}
