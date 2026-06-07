package padroesestruturais.proxy;

public class Profissional {

    private String nome;
    private boolean medico;

    public Profissional(String nome, boolean medico) {
        this.nome = nome;
        this.medico = medico;
    }

    public String getNome() {
        return nome;
    }

    public boolean isMedico() {
        return medico;
    }
}
