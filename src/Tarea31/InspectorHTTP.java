package Tarea31;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Scanner;

public class InspectorHTTP {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce una URL: ");
        String url = teclado.nextLine().trim();

        try {
            if (url.isEmpty()) {
                System.out.println("Error: no has introducido ninguna URL.");
                return;
            }

            HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(4)).followRedirects(HttpClient.Redirect.NORMAL).build();

            HttpRequest peticion = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofSeconds(4)).GET().build();

            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());

            int codigo = respuesta.statusCode();

            String cuerpo = respuesta.body();

            System.out.println("Código de estado: " + codigo);

            if (codigo >= 200 && codigo < 300) {
                System.out.println("Significado: Éxito");
            } else if (codigo >= 300 && codigo < 400) {
                System.out.println("Significado: Redirección");
            } else if (codigo >= 400 && codigo < 500) {
                System.out.println("Significado: Error del cliente");
            } else if (codigo >= 500 && codigo < 600) {
                System.out.println("Significado: Error del serrvidor");
            } else {
                System.out.println("Significado: Código no reconocido");
            }

            System.out.println("Número de caracteres: " + cuerpo.length());

            if (codigo == 200) {
                Files.writeString(Path.of("pagina.html"), cuerpo);

                System.out.println("HTML guardado en pagina.html");
            }
        } catch (HttpTimeoutException e) {
            System.out.println("Error: la petición ha superado los 4 segundos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: la URL está mal escrita o no es válida.");
        } catch (IOException e) {
            System.out.println("Error: no se ha podido establecer la conexión.");
        } catch (InterruptedException e) {
            System.out.println("Error: la petición ha sido interrumpida.");
            Thread.currentThread().interrupt();
        } finally {
            teclado.close();
        }
    }
}
