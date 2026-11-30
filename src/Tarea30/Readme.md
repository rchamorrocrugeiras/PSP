# Tarea 30 - Juego Adivina el Número Multijugador

## Partida de prueba con nc

Para realizar la prueba, primero arrancamos el servidor:

```bash
java Servidor
```

Después arrancamos el cliente:

```bash
java Cliente
```

Ejemplo de partida (real)

![EjemploPartida.png](capturas/EjemploPartida.png)

También comprobamos el comando ADIOS en otra conexión:

![EjemploADIOS.png](capturas/EjemploADIOS.png)

Por último comprobamos el comando RECORD:

![EjemploRECORD.png](capturas/EjemploRECORD.png)

## Desconexión del cliente

Si el cliente se cierra mediante Ctrl+C, el servidor detecta
la desconexión y continúa funcionando sin mostrar una traza
de excepción.

## Ejecución

1. Ejecutar primero Servidor.java.
2. Ejecutar Cliente.java.
3. Introducir números entre 1 y 100.
4. Seguir las indicaciones del servidor hasta acertar.
5. También se puede escribir ADIOS para salir o RECORD para ver quien tiene la mejor puntuación.
