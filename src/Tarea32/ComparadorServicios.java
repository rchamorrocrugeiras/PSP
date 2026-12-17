package Tarea32;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Scanner;

public class ComparadorServicios {
    private static final int NUM_PETICIONES = 3;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("COMPARADOR DE SERVICIOS");

        System.out.print("Introduce la primera URL: ");
        String url1 = sc.nextLine();

        System.out.print("Introduce la segunda URL: ");
        String url2 = sc.nextLine();

        HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).followRedirects(HttpClient.Redirect.NORMAL).build();

        ResultadoWeb web1 = medirWeb(cliente, url1);
        ResultadoWeb web2 = medirWeb(cliente, url2);

        System.out.println("\nRESULTADOS");

        mostrarResultado(web1);
        mostrarResultado(web2);

        if (web1 != null && web2 != null) {
            System.out.println("\nCOMPARACION");

            if (web1.tiempoMedio < web2.tiempoMedio) {
                System.out.printf("La web mas rapida ha sido: %s con una media de %.2f ms%n", web1.url, web1.tiempoMedio);

            } else if (web2.tiempoMedio < web1.tiempoMedio) {
                System.out.printf("La web mas rapida ha sido: %s con una media de %.2f ms%n", web2.url, web2.tiempoMedio);

            } else {
                System.out.println("Las dos webs tienen el mismo tiempo medio.");
            }
        }

        if (web1 != null && web2 != null) {
            if (web1.caracteres > web2.caracteres) {
                System.out.printf("La web con mas contenido ha sido: %s con %d caracteres%n", web1.url, web1.caracteres);

            } else if (web2.caracteres > web1.caracteres) {
                System.out.printf("La web con mas contenido ha sido: %s con %d caracteres%n", web2.url, web2.caracteres);

            } else {
                System.out.println("Las dos webs tienen el mismo contenido.");
            }
        }
        sc.close();
    }

    public static ResultadoWeb medirWeb(HttpClient cliente, String url) {
        long tiempoTotal = 0;
        long caracteresTotal = 0;
        int peticionesCorrectas = 0;

        System.out.println("\nAnalizando: " + url);

        try {
            URI direccion = URI.create(url);

            HttpRequest peticion = HttpRequest.newBuilder().uri(direccion).timeout(Duration.ofSeconds(5)).GET().build();

            for (int i = 1; i <= NUM_PETICIONES; i++) {
                try {
                    long inicio = System.nanoTime();

                    HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());

                    long fin = System.nanoTime();

                    long tiempo = fin - inicio;

                    tiempoTotal += tiempo;
                    caracteresTotal += respuesta.body().length();

                    peticionesCorrectas++;

                    System.out.printf("Peticion %d: %.2f ms%n", i, tiempo / 1_000_000.0);

                } catch (IOException e) {
                    System.out.println("Error en la peticion " + i + ": no se pudo conectar.");

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    System.out.println("La peticion fue interrumpida.");

                    break;
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: la URL introducida no es valida.");
        }

        if (peticionesCorrectas == 0) {
            System.out.println("La web no responde y no se tendra en cuenta.");

            return null;
        }

        double tiempoMedio = (tiempoTotal / 1_000_000.0) / peticionesCorrectas;

        int caracteresMedios = (int) Math.round((double) caracteresTotal / peticionesCorrectas);

        return new ResultadoWeb(url, tiempoMedio, caracteresMedios);
    }

    public static void mostrarResultado(ResultadoWeb web) {
        if (web != null) {
            System.out.printf("Web: %s | Tiempo medio: %.2f ms | Caracteres: %d%n", web.url, web.tiempoMedio, web.caracteres);
        }
    }

    static class ResultadoWeb {
        String url;
        double tiempoMedio;
        int caracteres;

        public ResultadoWeb(String url, double tiempoMedio, int caracteres) {
            this.url = url;
            this.tiempoMedio = tiempoMedio;
            this.caracteres = caracteres;
        }
    }
}
