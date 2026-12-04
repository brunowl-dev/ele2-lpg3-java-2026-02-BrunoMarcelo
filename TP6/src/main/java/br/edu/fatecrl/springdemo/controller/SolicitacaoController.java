// Alunos: Bruno Antonio Wai Lu e Marcelo Azevedo
package br.edu.fatecrl.springdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import br.edu.fatecrl.springdemo.model.Solicitacao;
import br.edu.fatecrl.springdemo.service.SolicitacaoService;

@Controller
public class SolicitacaoController 
{
	private final SolicitacaoService service;
	
	public SolicitacaoController(SolicitacaoService service)
	{
		this.service = service;
	}
	
	@GetMapping("/solicitacoes/nova")
	public String mostraFormulario()
	{
		return "formulario";
	}

	@PostMapping("/solicitacoes/nova")
	public String cadastrar(@RequestParam String nome, @RequestParam String email, @RequestParam String titulo, @RequestParam String categoria, @RequestParam String prioridade)
	{
		service.cadastrar(nome, email, titulo, categoria, prioridade);
		return "redirect:/solicitacoes";
	}
	
	@GetMapping("/solicitacoes")
	public String mostrarLista(Model model)
	{
		model.addAttribute("solicitacoes", service.getSolicitacoes());
		return "lista";
	}
	
	@GetMapping("/solicitacoes/{id}")
	public String mostrarDetalhes(@PathVariable int id, Model model)
	{
		Solicitacao solicitacao = service.pesquisaSolicitacao(id);

		if (solicitacao == null)
		{
			return "redirect:/solicitacoes";
		}

		model.addAttribute("solicitacao", solicitacao);
		return "detalhes";
	}
	
	@PostMapping("/solicitacoes/{id}/status")
	public String alteraStatus(@PathVariable int id, @RequestParam String status)
	{
		boolean alterado = service.alterarStatus(id, status);

		if (alterado == false)
		{
			return "redirect:/solicitacoes";
		}

		return "redirect:/solicitacoes/" + id;
	}
}
