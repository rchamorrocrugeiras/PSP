# Tarea 31 · Inspector HTTP

## Pruebas realizadas

| Prueba | URL | Resultado esperado |
|---|---|---|
| Página correcta | https://www.google.es | 200 - Éxito |
| Página inexistente | https://www.google.es/diego-parguela | 404 - Error del cliente |
| URL incorrecta | www.google.es | Error de URL |
| Tiempo agotado | https://httpbin.org/delay/6 | Timeout |

## Capturas de ejecución

- Página correcta
![Pagina_correcta.png](capturas/Pagina_correcta.png)
- Página inexistente
![Pagina_inexistente.png](capturas/Pagina_inexistente.png)
- URL incorrecta
![URL_incorrecta.png](capturas/URL_incorrecta.png)
- Tiempo agotado
![Tiempo_agotado.png](capturas/Tiempo_agotado.png)

## Gestión de errores

El programa controla los siguientes errores:

- `HttpTimeoutException`: cuando se supera el tiempo límite de 4 segundos.
- `IllegalArgumentException`: cuando la URL no es válida.
- `IOException`: cuando no se puede establecer la conexión.
- `InterruptedException`: cuando se interrumpe la petición.

Los errores se muestran mediante mensajes por consola, evitando que el programa termine mostrando una traza de error.

## Declaración de uso de IA

He utilizado ChatGPT como herramienta de apoyo para comprender el funcionamiento de HttpClient, las peticiones GET, los códigos de estado HTTP y el tratamiento de excepciones.

También me ha ayudado a organizar el README, pero en ningún momento me ha proporcionado código que luego haya copiado y pegado en la práctica.