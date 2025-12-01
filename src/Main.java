public class Main {
    public static void main(String[] args) {
        ListaTareas lista = new ListaTareas();

        // 1. Agregar tareas nuevas (se ordenarán automáticamente)
        System.out.println("--- Agregando Tareas ---");
        lista.agregarTarea(new Tarea("Hacer la compra", "media"));
        lista.agregarTarea(new Tarea("Terminar el proyecto de Java", "alta"));
        lista.agregarTarea(new Tarea("Lavar la ropa", "baja"));
        lista.agregarTarea(new Tarea("Pagar las facturas", "alta"));

        // 3. Mostrar todas las tareas pendientes (debe estar ordenado: alta, media, baja)
        lista.mostrarTodasPendientes();

        // 5. Mostrar solo las tareas de alta prioridad
        lista.mostrarSoloAltaPrioridad();

        // 4. Buscar una tarea específica por su descripción
        lista.buscarTareaPorDescripcion("Hacer la compra");
        lista.buscarTareaPorDescripcion("Tarea Inexistente");

        // 2. Marcar tareas como completadas (eliminándolas de la lista)
        System.out.println("\n--- Completando Tareas ---");
        lista.marcarComoCompletada("Lavar la ropa");
        lista.marcarComoCompletada("Tarea Inexistente");

        // Mostrar la lista después de eliminar
        lista.mostrarTodasPendientes();
    }
}