// Alunos: Bruno Antonio Wai Lu e Marcelo Azevedo
package br.edu.fatecrl.springdemo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import br.edu.fatecrl.springdemo.model.Solicitacao;

@Service
public class SolicitacaoService {
	private int contador = 0;
	private List<Solicitacao> solicitacoes = new ArrayList<>(); 
	
	public void cadastrar(String nome, String email, String titulo, String categoria, String prioridade)
	{
		Solicitacao solicitacao = new Solicitacao(nome, email, titulo, categoria, prioridade);
		solicitacao.setId(contador+1);
		solicitacao.setStatus("Aberta");
		solicitacoes.add(solicitacao);
		this.contador++;
	}

	public List<Solicitacao> getSolicitacoes() 
	{
		return solicitacoes;
	}
	
	public Solicitacao pesquisaSolicitacao(int pesquisa) 
	{
		int i;
		for (i = 0; i < solicitacoes.size(); i++)
		{
			if (this.solicitacoes.get(i).getId() == pesquisa)
			{
				return solicitacoes.get(i);
			}
		}
		
		return null;
	}
	
	public boolean alterarStatus(int pesquisa, String status)
	{
		Solicitacao solicitacao = pesquisaSolicitacao(pesquisa);
		
		if (solicitacao == null)
		{
			return false;
		}
		
		else
		{
			if (status.equals("Aberta") || status.equals("Em andamento") || status.equals("Concluída"))
			{
				solicitacao.setStatus(status);
				return true;
			}
			return false;
		}
	}
}
