public class Main {
    public static void main(String[] args) {
        HistorialNavegacion historial = new HistorialNavegacion();

        // 1. Agregar nuevas páginas visitadas
        System.out.println("--- Navegación Inicial ---");
        historial.agregarPagina("https://google.com", "Google");
        historial.agregarPagina("https://java.com", "Oracle Java");
        historial.agregarPagina("https://stackoverflow.com", "Stack Overflow");
        historial.mostrarHistorial();

        // 2. Navegar hacia atrás
        System.out.println("\n--- Navegando Atrás ---");
        historial.navegarAtras();
        historial.navegarAtras(); // Ahora en Google
        historial.mostrarHistorial();

        // 3. Navegar hacia adelante
        System.out.println("\n--- Navegando Adelante ---");
        historial.navegarAdelante(); // De Google a Oracle Java
        historial.mostrarHistorial();

        // 4. Agregar una nueva página (debe eliminar Stack Overflow del "futuro")
        System.out.println("\n--- Nueva Visita Intermedia (Borra futuro) ---");
        historial.agregarPagina("https://reddit.com", "Reddit");
        historial.mostrarHistorial(); // Stack Overflow ha desaparecido

        // 5. Probar límite de 10 páginas
        System.out.println("\n--- Probando Límite de Historial ---");
        for (int i = 0; i < 9; i++) { // Agregamos 9 más (3 + 9 = 12 total, debe quedar en 10)
            historial.agregarPagina("https://site" + i + ".com", "Sitio " + (i + 1));
        }
        historial.mostrarHistorial(); // Debe mostrar 10 páginas (eliminó Google y Oracle Java)

        // 6. Reto Adicional: Favoritos
        System.out.println("\n--- Sistema de Favoritos ---");
        historial.marcarFavorito("Foro Principal"); // La página actual es "Sitio 8"
        historial.agregarPagina("https://ultimapagina.com", "Última Página Importante");
        historial.marcarFavorito("Ultima Visita"); // La página actual es "Última Página Importante"
        historial.mostrarFavoritos();

        System.out.println("\n--- Acceder a Favorito ---");
        historial.accederFavorito("Foro Principal"); // Navega y agrega "Sitio 8"
        historial.mostrarHistorial();

        // 7. Buscar una página
        historial.buscarPagina("pagina");
        historial.buscarPagina("java");

        // 8. Limpiar el historial
        System.out.println("\n--- Limpiando ---");
        historial.limpiarHistorial();
        historial.mostrarHistorial();
    }
}