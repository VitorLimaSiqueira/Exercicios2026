package streaming;

public class Main {
    public static void main(String[] args) {
        Ator prota = new Ator("A", "B", "C");
        Ator antagonista = new Ator("D", "E", "F");
        Ator convidado = new Ator("G", "H", "I");

        Filme filme = new Filme();
        filme.setTitulo("abcdario");
        filme.getElencoFilme().addAtor(convidado);
        filme.getElencoFilme().addAtor(antagonista);
        filme.getElencoFilme().addAtor(prota);
        
        
    }
}
