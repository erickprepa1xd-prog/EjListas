import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class ListaTareas {
    // Implementa tu lista personalizada aqui
    private List<Tarea> tareasPendientes;

    public ListaTareas() {
        this.tareasPendientes = new ArrayList<>();
    }

    /**
     * Agrega una tarea nueva a la lista.
     * Implementa el reto adicional: ordena la lista por prioridad al insertar.
     * El orden deseado es: alta, media, baja.
     * @param tarea La tarea a agregar.
     */
    public void agregarTarea(Tarea tarea) {
        tareasPendientes.add(tarea);
        // Reto Adicional: Ordenar las tareas por prioridad (alta, media, baja)
        ordenarTareasPorPrioridad();
        System.out.println("✅ Tarea agregada: " + tarea.getDescripcion());
    }

    /**
     * Implementa el método de ordenación.
     */
    private void ordenarTareasPorPrioridad() {
        tareasPendientes.sort(new Comparator<Tarea>() {
            @Override
            public int compare(Tarea t1, Tarea t2) {
                // Definir el orden de prioridad: alta (0), media (1), baja (2)
                int p1 = obtenerValorPrioridad(t1.getPrioridad());
                int p2 = obtenerValorPrioridad(t2.getPrioridad());
                return Integer.compare(p1, p2);
            }

            private int obtenerValorPrioridad(String prioridad) {
                switch (prioridad) {
                    case "alta":
                        return 0;
                    case "media":
                        return 1;
                    case "baja":
                        return 2;
                    default:
                        return 3; // Para cualquier otra prioridad
                }
            }
        });
    }

    /**
     * Marca una tarea como completada (eliminándola de la lista) por su descripción.
     * @param descripcion La descripción de la tarea a completar.
     * @return true si la tarea fue encontrada y eliminada, false en caso contrario.
     */
    public boolean marcarComoCompletada(String descripcion) {
        boolean eliminada = tareasPendientes.removeIf(tarea ->
                tarea.getDescripcion().equalsIgnoreCase(descripcion)
        );

        if (eliminada) {
            System.out.println("🎉 Tarea completada y eliminada: " + descripcion);
        } else {
            System.out.println("❌ Tarea no encontrada: " + descripcion);
        }
        return eliminada;
    }

    /**
     * Muestra todas las tareas pendientes.
     */
    public void mostrarTodasPendientes() {
        System.out.println("\n--- 📋 Tareas Pendientes ---");
        if (tareasPendientes.isEmpty()) {
            System.out.println("¡No hay tareas pendientes!");
            return;
        }
        for (int i = 0; i < tareasPendientes.size(); i++) {
            System.out.println((i + 1) + ". " + tareasPendientes.get(i));
        }
        System.out.println("--------------------------");
    }

    /**
     * Busca una tarea específica por su descripción.
     * @param descripcion La descripción a buscar.
     */
    public void buscarTareaPorDescripcion(String descripcion) {
        System.out.println("\n--- 🔍 Resultado de la Búsqueda ---");

        List<Tarea> encontradas = new ArrayList<>();
        for (Tarea tarea : tareasPendientes) {
            if (tarea.getDescripcion().equalsIgnoreCase(descripcion)) {
                encontradas.add(tarea);
            }
        }

        if (encontradas.isEmpty()) {
            System.out.println("No se encontró ninguna tarea con la descripción: " + descripcion);
        } else {
            System.out.println("Tareas encontradas:");
            for (Tarea tarea : encontradas) {
                System.out.println(tarea);
            }
        }
        System.out.println("----------------------------------");
    }

    /**
     * Muestra solo las tareas de alta prioridad.
     */
    public void mostrarSoloAltaPrioridad() {
        System.out.println("\n--- 🔥 Tareas de Alta Prioridad ---");

        boolean hayAlta = false;
        for (Tarea tarea : tareasPendientes) {
            if (tarea.getPrioridad().equals("alta")) {
                System.out.println(tarea);
                hayAlta = true;
            }
        }

        if (!hayAlta) {
            System.out.println("No hay tareas de alta prioridad.");
        }
        System.out.println("----------------------------------");
    }
}