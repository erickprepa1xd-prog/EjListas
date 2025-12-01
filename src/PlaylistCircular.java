import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PlaylistCircular {

    // Clase interna para el nodo de la lista doblemente enlazada
    private class Nodo {
        Cancion cancion;
        Nodo siguiente;
        Nodo anterior;

        Nodo(Cancion cancion) {
            this.cancion = cancion;
            // Al inicio, los punteros se asignan al insertar en la lista.
        }
    }

    private Nodo cabeza; // Puntero al primer nodo
    private Nodo cancionActual; // Puntero a la canción que se está reproduciendo
    private int tamano;

    public PlaylistCircular() {
        this.cabeza = null;
        this.cancionActual = null;
        this.tamano = 0;
    }

    /**
     * Agrega canciones (título y artista) al final de la playlist.
     */
    public void agregarCancion(String titulo, String artista) {
        Cancion nuevaCancion = new Cancion(titulo, artista);
        Nodo nuevoNodo = new Nodo(nuevaCancion);

        if (cabeza == null) {
            // Primer elemento: es el anterior y el siguiente de sí mismo.
            cabeza = nuevoNodo;
            cancionActual = nuevoNodo;
            nuevoNodo.siguiente = nuevoNodo;
            nuevoNodo.anterior = nuevoNodo;
        } else {
            // Insertar antes de la cabeza para mantener la circularidad
            Nodo ultimo = cabeza.anterior;

            nuevoNodo.siguiente = cabeza;
            nuevoNodo.anterior = ultimo;
            cabeza.anterior = nuevoNodo;
            ultimo.siguiente = nuevoNodo;

            // Si quieres que el nuevo nodo sea la nueva cabeza, haz: cabeza = nuevoNodo;
            // De lo contrario, se inserta al final (antes de la cabeza)
        }
        tamano++;
        System.out.println("✅ Agregada: " + nuevaCancion);
    }

    /**
     * Reproducir la siguiente canción (circular).
     */
    public void reproducirSiguienteCancion() {
        if (cancionActual != null) {
            cancionActual = cancionActual.siguiente;
            mostrarCancionActual();
        } else {
            System.out.println("❌ La playlist está vacía.");
        }
    }

    /**
     * Reproducir la canción anterior (circular).
     */
    public void reproducirCancionAnterior() {
        if (cancionActual != null) {
            cancionActual = cancionActual.anterior;
            mostrarCancionActual();
        } else {
            System.out.println("❌ La playlist está vacía.");
        }
    }

    public void eliminarCancionActual() {
        if (cancionActual == null) {
            System.out.println("❌ La playlist está vacía. No hay nada que eliminar.");
            return;
        }

        System.out.println("🗑️ Eliminando: " + cancionActual.cancion);

        if (tamano == 1) {
            // Última canción
            cabeza = null;
            cancionActual = null;
        } else {
            // Re-enlazar los nodos adyacentes
            cancionActual.anterior.siguiente = cancionActual.siguiente;
            cancionActual.siguiente.anterior = cancionActual.anterior;

            // Mover el puntero de la canción actual a la siguiente
            Nodo cancionAEliminar = cancionActual;
            cancionActual = cancionActual.siguiente;

            // Si se eliminó la cabeza, mover la cabeza al nuevo inicio
            if (cancionAEliminar == cabeza) {
                cabeza = cancionActual;
            }
        }
        tamano--;
        mostrarCancionActual();
    }

    public void mostrarCancionActual() {
        if (cancionActual != null) {
            System.out.println("▶️ Reproduciendo: " + cancionActual.cancion);
        } else {
            System.out.println("🎶 La playlist está vacía.");
        }
    }

    public void mostrarTodasLasCanciones() {
        System.out.println("\n--- 🎧 Playlist Completa (Total: " + tamano + " canciones) ---");
        if (cabeza == null) {
            System.out.println("La playlist está vacía.");
            return;
        }

        Nodo actual = cabeza;
        do {
            String indicador = (actual == cancionActual) ? " [▶️ ACTUAL]" : "";
            System.out.println("  " + actual.cancion + indicador);
            actual = actual.siguiente;
        } while (actual != cabeza);
        System.out.println("-------------------------------------------------------");
    }

    public void modoAleatorio() {
        if (cabeza == null) {
            System.out.println("❌ Playlist vacía. No se puede iniciar el modo aleatorio.");
            return;
        }

        // 1. Obtener todas las canciones en una lista temporal
        List<Cancion> listaTemporal = new ArrayList<>();
        Nodo actual = cabeza;
        do {
            listaTemporal.add(actual.cancion);
            actual = actual.siguiente;
        } while (actual != cabeza);

        // 2. Mezclar la lista para obtener el orden aleatorio
        Collections.shuffle(listaTemporal);

        System.out.println("\n--- 🔀 Modo Aleatorio Iniciado ---");

        // 3. Reproducir en el nuevo orden
        for (Cancion cancion : listaTemporal) {
            System.out.println("🔀 Reproduciendo (Aleatorio): " + cancion);
            // Simular una pausa entre canciones
            try {
                Thread.sleep(500); // Espera de 0.5 segundos
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("---------------------------------");
        System.out.println("✅ Modo Aleatorio finalizado. Todas las canciones reproducidas.");

        // Regresar el puntero cancionActual a la cabeza después del modo aleatorio
        cancionActual = cabeza;
    }
}