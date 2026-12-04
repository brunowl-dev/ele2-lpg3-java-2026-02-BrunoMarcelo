package servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.Participante;
import business.Inscricao;

/**
 * Servlet implementation class ServletInscricao
 */
@WebServlet("/ServletInscricao")
public class ServletInscricao extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletInscricao() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("index.jsp").forward(request, response); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Inscricao pessoa = new Inscricao(request.getParameter("txtNome"), request.getParameter("txtEmail"), request.getParameter("caixaTipoPart"), request.getParameter("caixaCategoria"));
		HttpSession session = request.getSession();
		
		request.setAttribute("participante", pessoa.getParticipante());
		session.setAttribute("participante", pessoa.getParticipante());
		request.setAttribute("valor", pessoa.getValor());
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/resultado.jsp");
		dispatcher.forward(request, response);
	}

}
