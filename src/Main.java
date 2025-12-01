public class Main {
    public static void main(String[] args) {
        PlaylistCircular playlist = new PlaylistCircular();

        // 1. Agregar canciones
        System.out.println("--- Agregando Canciones ---");
        playlist.agregarCancion("Bohemian Rhapsody", "Queen");
        playlist.agregarCancion("Imagine", "John Lennon");
        playlist.agregarCancion("Hotel California", "Eagles");
        playlist.agregarCancion("Smells Like Teen Spirit", "Nirvana");

        // Mostrar la canción inicial
        System.out.println("\n--- Estado Inicial ---");
        playlist.mostrarCancionActual();

        // 2. Reproducir la siguiente canción (circular)
        System.out.println("\n--- Siguiente ---");
        playlist.reproducirSiguienteCancion(); // De "Bohemian Rhapsody" a "Imagine"
        playlist.reproducirSiguienteCancion(); // De "Imagine" a "Hotel California"

        // 3. Reproducir la canción anterior (circular)
        System.out.println("\n--- Anterior ---");
        playlist.reproducirCancionAnterior(); // De "Hotel California" a "Imagine"

        // 6. Mostrar todas las canciones
        playlist.mostrarTodasLasCanciones();

        // Forzar circularidad (ir de la primera a la última o viceversa)
        System.out.println("\n--- Probando Circularidad (Anterior a la última) ---");
        playlist.reproducirCancionAnterior(); // De "Imagine" a "Bohemian Rhapsody"
        playlist.reproducirCancionAnterior(); // De "Bohemian Rhapsody" a "Smells Like Teen Spirit" (el último insertado)

        // 4. Eliminar la canción actual (Smells Like Teen Spirit)
        System.out.println("\n--- Eliminando Canción Actual ---");
        playlist.eliminarCancionActual();

        // 6. Mostrar todas las canciones después de eliminar
        playlist.mostrarTodasLasCanciones();

        // 7. Reto Adicional: Modo Aleatorio
        playlist.modoAleatorio();

        // 5. Mostrar la canción que está reproduciéndose
        System.out.println("\n--- Canción Actual después de Modo Aleatorio ---");
        playlist.mostrarCancionActual();
    }
}