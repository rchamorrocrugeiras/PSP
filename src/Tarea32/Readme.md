# Tarea 32 · Comparador de servicios

## Funcionamiento del programa

1. El usuario introduce dos direcciones URL.
2. Se crea un único cliente HTTP (`HttpClient`).
3. Se llama al método `medirWeb()` para analizar cada página.
4. Se realizan tres peticiones a cada web.
5. Se mide el tiempo de cada petición mediante `System.nanoTime()`.
6. Se calcula el tiempo medio y el número medio de caracteres.
7. Se muestran los resultados mediante `mostrarResultado()`.
8. Se comparan las dos páginas para indicar cuál es más rápida y cuál tiene más contenido.

## Capturas de ejecución

- Dos webs que funcionan:
  ![2_webs_funcionan.png](capturas/2_webs_funcionan.png)
- Una de las dos webs no responde:
  ![Una_web_no_responde.png](capturas/Una_web_no_responde.png)

## Gestión de errores

El programa utiliza bloques `try-catch` para controlar los posibles errores durante las peticiones HTTP.

| Error | Causa | Solución aplicada |
|---|---|---|
| IOException | No se puede establecer la conexión con la página. | Se muestra un mensaje y se continúa con las siguientes peticiones. |
| InterruptedException | La petición HTTP ha sido interrumpida. | Se restaura el estado de interrupción del hilo y se detiene el bucle de peticiones. |
| IllegalArgumentException | La URL introducida no tiene un formato válido. | Se muestra un mensaje indicando que la URL no es válida. |
| Todas las peticiones fallan | No se consigue ninguna respuesta correcta. | El método devuelve `null

## Declaración de uso de IA

He utilizado ChatGPT como herramienta de apoyo para comprender el funcionamiento de HttpClient, las peticiones GET, los códigos de estado HTTP y el tratamiento de excepciones.

También me ha ayudado a organizar el README, pero en ningún momento me ha proporcionado código que luego haya copiado y pegado en la práctica.