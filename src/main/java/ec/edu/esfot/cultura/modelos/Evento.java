package ec.edu.esfot.cultura.modelos;

public class Evento {
    private final int id;
    private final String titulo;
    private final String lugar;
    private final int aforo;
    private final String categoria;

    public Evento(int id, String titulo, String lugar,
                  int aforo, String categoria) {
        this.id = id;
        this.titulo = titulo;
        this.lugar = lugar;
        this.aforo = aforo;
        this.categoria = categoria;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getLugar() { return lugar; }
    public int getAforo() { return aforo; }
    public String getCategoria() { return categoria; }
}
