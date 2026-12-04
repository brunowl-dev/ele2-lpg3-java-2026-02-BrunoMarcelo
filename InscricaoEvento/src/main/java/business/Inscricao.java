package business;
import model.Participante;

public class Inscricao {
	private Participante pessoa;
	private float valor = 0;
	
	public Inscricao(String nome, String email, String tipo, String categoria)
	{
		this.pessoa = new Participante(nome, email, tipo, categoria);
		if (categoria.equals("Aluno"))
		{
			this.valor += 30;
		}
		else if (categoria.equals("Professor")) {
			this.valor += 50;
		}
		else {
			this.valor += 80;
		}
		
		if (tipo.equals("Online"))
		{
			this.valor -= valor * 0.2;
		}
	}
	
	public Participante getParticipante()
	{
		return pessoa;
	}
	
	public float getValor()
	{
		return valor;
	}
}
