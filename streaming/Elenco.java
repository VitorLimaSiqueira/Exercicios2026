package streaming;

import java.util.LinkedList;
import java.util.List;

public class Elenco {
    private List<Ator> atores;

    public Elenco() {
        atores = new LinkedList<Ator>();
    }

    public List<Ator> getAtores() {
        return atores;
    }

    public void setAtores(List<Ator> atores) {
        this.atores = atores;
    }

    //agregacao
    public void addAtor(Ator ator) {
        atores.add(ator);
    }
}
