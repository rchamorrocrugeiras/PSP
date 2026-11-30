package Tarea30;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        try {
            Socket socket = new Socket("localhost", 5000);

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            System.out.print("Introduce tu nombre: ");
            String nombre = teclado.nextLine();

            salida.println("HOLA " + nombre);

            String respuesta = entrada.readLine();

            System.out.println("Servidor: " + respuesta);

            if (respuesta == null || respuesta.startsWith("ERR")) {
                socket.close();
                return;
            }

            boolean continuar = true;

            while (continuar) {
                System.out.print("Introduce un número, RECORD o ADIOS: ");
                String mensaje = teclado.nextLine();

                salida.println(mensaje);

                respuesta = entrada.readLine();

                if (respuesta == null) {
                    break;
                }

                System.out.println("Servidor: " + respuesta);

                if (mensaje.equalsIgnoreCase("ADIOS") ||
                        respuesta.startsWith("ACIERTO")) {
                    continuar = false;
                }
            }
            socket.close();
        } catch (IOException e) {
            System.out.println("No se pudo conectar con el servidor.");
        }
    }
}
