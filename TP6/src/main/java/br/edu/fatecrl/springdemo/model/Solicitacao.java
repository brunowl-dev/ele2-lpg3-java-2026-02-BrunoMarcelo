// Alunos: Bruno Antonio Wai Lu e Marcelo Azevedo
package br.edu.fatecrl.springdemo.model;

public class Solicitacao 
{
	private int id;
	private String nome, email, titulo, categoria, prioridade, status;	
	
	public Solicitacao(String nome, String email, String titulo, String categoria, String prioridade)
	{
		this.nome = nome;
		this.email = email;
		this.titulo = titulo;
		this.categoria = categoria;
		this.prioridade = prioridade;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getCategoria() {
		return categoria;
	}

	public String getPrioridade() {
		return prioridade;
	}
	
	
}
