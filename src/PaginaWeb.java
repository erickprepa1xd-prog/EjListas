import java.util.Date;

public class PaginaWeb {
    private String url;
    private String titulo;
    private Date fechaVisita;

    /**
     * Constructor
     */
    public PaginaWeb(String url, String titulo) {
        this.url = url;
        this.titulo = titulo;
        this.fechaVisita = new Date(); // Registra el tiempo actual de la visita
    }

    // Getters
    public String getUrl() {
        return url;
    }

    public String getTitulo() {
        return titulo;
    }

    public Date getFechaVisita() {
        return fechaVisita;
    }

    @Override
    public String toString() {
        return titulo + " (" + url + ") - Visita: " + fechaVisita;
    }
}