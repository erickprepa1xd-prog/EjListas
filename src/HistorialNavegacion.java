import java.util.LinkedList;
import java.util.ListIterator;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class HistorialNavegacion {
    // Implementa tu lista personalizada aqui
    // LinkedList es ideal ya que soporta el puntero ListIterator para navegación bidireccional
    private final LinkedList<PaginaWeb> historial;

    // Puntero interno que simula la posición actual del usuario en el historial.
    // Usamos el índice de la lista.
    private int currentIndex;

    // Limitar el historial a un máximo de 10
    private final int MAX_HISTORIAL = 10;

    // Reto adicional: Sistema de "favoritos"
    // Usamos un HashMap: Clave (Nombre del favorito), Valor (Objeto PaginaWeb)
    private final Map<String, PaginaWeb> favoritos;

    public HistorialNavegacion() {
        this.historial = new LinkedList<>();
        this.currentIndex = -1; // -1 indica que el historial está vacío
        this.favoritos = new HashMap<>();
    }

    /**
     * Agrega nuevas páginas visitadas (URL y título)
     * Implementa la limpieza de entradas "futuras" (después de navegar atrás)
     * e implementa el límite de MAX_HISTORIAL.
     */
    public void agregarPagina(String url, String titulo) {
        PaginaWeb nuevaPagina = new PaginaWeb(url, titulo);

        // 1. Limpiar entradas "futuras" si el usuario se movió atrás
        if (currentIndex < historial.size() - 1) {
            // Se usa subList para obtener la porción a eliminar y luego se limpia
            historial.subList(currentIndex + 1, historial.size()).clear();
        }

        // 2. Agregar la nueva página
        historial.add(nuevaPagina);
        currentIndex = historial.size() - 1; // El puntero se mueve a la nueva posición

        // 3. Limitar el historial a un máximo de 10 páginas (eliminar las más antiguas)
        if (historial.size() > MAX_HISTORIAL) {
            historial.removeFirst();
            currentIndex--; // El índice debe ajustarse al eliminar el primer elemento
        }

        System.out.println("✅ Visitando: " + nuevaPagina.getTitulo());
    }

    /**
     * Devuelve la página web actual.
     */
    public PaginaWeb getPaginaActual() {
        if (currentIndex >= 0 && currentIndex < historial.size()) {
            return historial.get(currentIndex);
        }
        return null;
    }

    /**
     * Navegar hacia atrás (página anterior).
     */
    public void navegarAtras() {
        if (currentIndex > 0) {
            currentIndex--;
            System.out.println("⬅️ Atrás a: " + getPaginaActual().getTitulo());
        } else if (currentIndex == 0) {
            System.out.println("❌ Ya estás en la primera página del historial.");
        } else {
            System.out.println("❌ Historial vacío.");
        }
    }

    /**
     * Navegar hacia adelante (página siguiente).
     */
    public void navegarAdelante() {
        if (currentIndex < historial.size() - 1) {
            currentIndex++;
            System.out.println("➡️ Adelante a: " + getPaginaActual().getTitulo());
        } else if (currentIndex == historial.size() - 1) {
            System.out.println("❌ Ya estás en la página más reciente.");
        } else {
            System.out.println("❌ Historial vacío.");
        }
    }

    /**
     * Mostrar el historial completo.
     */
    public void mostrarHistorial() {
        System.out.println("\n--- 📜 Historial de Navegación (Máx: " + MAX_HISTORIAL + " págs) ---");
        if (historial.isEmpty()) {
            System.out.println("El historial está vacío.");
            return;
        }

        for (int i = 0; i < historial.size(); i++) {
            String indicador = (i == currentIndex) ? " [📍 ACTUAL]" : "";
            System.out.println((i + 1) + ". " + historial.get(i).getTitulo() + indicador);
        }
        System.out.println("---------------------------------------------------------------");
    }

    /**
     * Buscar una página específica en el historial (por título).
     */
    public void buscarPagina(String termino) {
        System.out.println("\n--- 🔍 Búsqueda: '" + termino + "' ---");
        boolean encontrado = false;
        for (PaginaWeb pagina : historial) {
            if (pagina.getTitulo().toLowerCase().contains(termino.toLowerCase()) ||
                    pagina.getUrl().toLowerCase().contains(termino.toLowerCase())) {
                System.out.println("Encontrado: " + pagina);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron coincidencias.");
        }
        System.out.println("-----------------------------------");
    }

    /**
     * Limpiar el historial completo.
     */
    public void limpiarHistorial() {
        historial.clear();
        currentIndex = -1;
        System.out.println("🗑️ Historial de navegación limpiado completamente.");
    }

    // --- Reto Adicional: Favoritos ---

    /**
     * Marca la página actual como favorita.
     */
    public void marcarFavorito(String nombreFavorito) {
        PaginaWeb actual = getPaginaActual();
        if (actual != null) {
            favoritos.put(nombreFavorito, actual);
            System.out.println("⭐ Página actual marcada como favorito: '" + nombreFavorito + "'");
        } else {
            System.out.println("❌ No hay página actual para marcar como favorito.");
        }
    }

    /**
     * Accede directamente a una página favorita (simula la navegación).
     */
    public void accederFavorito(String nombreFavorito) {
        PaginaWeb favorito = favoritos.get(nombreFavorito);
        if (favorito != null) {
            // Para simular el acceso, se agrega como una nueva visita
            agregarPagina(favorito.getUrl(), favorito.getTitulo());
            System.out.println("🚀 Navegando a favorito: " + favorito.getTitulo());
        } else {
            System.out.println("❌ Favorito '" + nombreFavorito + "' no encontrado.");
        }
    }

    /**
     * Muestra todos los favoritos.
     */
    public void mostrarFavoritos() {
        System.out.println("\n--- ⭐ Favoritos Guardados ---");
        if (favoritos.isEmpty()) {
            System.out.println("No hay favoritos guardados.");
            return;
        }
        favoritos.forEach((nombre, pagina) -> {
            System.out.println("  [" + nombre + "]: " + pagina.getTitulo());
        });
        System.out.println("-----------------------------");
    }
}