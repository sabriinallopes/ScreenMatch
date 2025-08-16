package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.dadosSerie;
import br.com.alura.screenmatch.service.ConsumoAPI;
import br.com.alura.screenmatch.service.convertDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner { //implementar linha de comando

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override //vira nosso main
    public void run(String... args) throws Exception {
       //INSTANCIAR A CLASSE DA API
        ConsumoAPI consumoAPI = new ConsumoAPI();
        var json = consumoAPI.obterDados("https://www.omdbapi.com/?t=True+blood&apikey=3b2a4d2e");
        System.out.println(json);

        convertDados convertDados = new convertDados();
        dadosSerie dados = convertDados.obterDados(json,dadosSerie.class);
        System.out.println(dados);
    }
}
