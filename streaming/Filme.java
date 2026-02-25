package streaming;

public class Filme {
    private String titulo;
    private Elenco elencoFilme;

    public Filme() {
    }

    public Filme(String titulo, Elenco elencoFilme) {
        this.titulo = titulo;
        this.elencoFilme = elencoFilme;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Elenco getElencoFilme() {
        return elencoFilme;
    }

    public void setElencoFilme(Elenco elencoFilme) {
        this.elencoFilme = elencoFilme;
    }
}
