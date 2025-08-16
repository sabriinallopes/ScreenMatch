package br.com.alura.screenmatch.service;

// Importa classes necessárias para trabalhar com requisições HTTP e exceções
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// Declara a classe ConsumoAPI
public class ConsumoAPI {

    //Criação de um metodo publico chamada obterDados que recebe uma String "endereco"
    public String obterDados(String endereco) {

        // Cria um cliente HTTP padrão para enviar requisições
        HttpClient client = HttpClient.newHttpClient();

        // Cria uma requisição HTTP GET para o endereço fornecido
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco)) // Converte a string 'endereco' em um objeto URI
                .build(); // Constrói a requisição

        // Declara a variável que armazenará a resposta
        HttpResponse<String> response = null;

        try {
            // Envia a requisição e espera pela resposta. o corpo da resposta será tratado como uma String
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            // Se ocorrer algum erro de I/O ou a thread for interrompida, lança uma exceção em tempo de execução
            throw new RuntimeException(e);
        }
        // Obtém o corpo da resposta (que deve ser um JSON, por exemplo)
        String json = response.body();

        // Retorna o corpo da resposta como String
        return json;
    }
}
