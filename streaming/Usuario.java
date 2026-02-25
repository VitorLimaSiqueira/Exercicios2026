package streaming;

import java.util.LinkedList;
import java.util.List;

public class Usuario {
    private String cpf;
    private String nome;
    private List<Perfil> perfis;

    public Usuario() {
        perfis = new LinkedList<Perfil>();
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Perfil> getPerfis() {
        return perfis;
    }

    public void setPerfis(List<Perfil> perfis) {
        this.perfis = perfis;
    }

    // composicao
    public void addPerfil(String nome, int idade) {
        Perfil perfil = new Perfil(nome, idade);
        perfis.add(perfil);
    }
}
