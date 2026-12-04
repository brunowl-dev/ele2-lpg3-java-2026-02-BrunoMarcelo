// Alunos: Bruno Antonio Wai Lu e Marcelo Azevedo
package br.edu.fatecrl.springdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringdemoApplication {

	public static void main(String[] args) {
		/* URL inicial: http://localhost:8080/solicitacoes */
		SpringApplication.run(SpringdemoApplication.class, args);
	}

}
