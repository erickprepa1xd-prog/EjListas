public class Tarea {
    private String descripcion;
    private String prioridad; // "alta", "media", "baja"

    /**
     * Constructor
     * @param descripcion La descripción de la tarea.
     * @param prioridad La prioridad de la tarea ("alta", "media", "baja").
     */
    public Tarea(String descripcion, String prioridad) {
        this.descripcion = descripcion;
        // Normalizar la prioridad para evitar errores de mayúsculas/minúsculas
        this.prioridad = prioridad.toLowerCase();
        if (!this.prioridad.equals("alta") && !this.prioridad.equals("media") && !this.prioridad.equals("baja")) {
            // Asignar una prioridad por defecto si es inválida
            this.prioridad = "media";
        }
    }

    // Getters y Setters
    public String getDescripcion() {
        return descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad.toLowerCase();
    }

    @Override
    public String toString() {
        return "[" + prioridad.toUpperCase() + "] " + descripcion;
    }
}