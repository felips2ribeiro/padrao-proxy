package padroesestruturais.proxy;

import java.util.Arrays;
import java.util.List;

public class Prontuario implements IProntuario {

    private Integer id;
    private String nome;
    private String cpf;
    private String historico;

    public Prontuario(int id) {
        this.id = id;
        Prontuario dados = BD.getProntuario(id);
        this.nome = dados.nome;
        this.cpf = dados.cpf;
        this.historico = dados.historico;
    }

    public Prontuario(Integer id, String nome, String cpf, String historico) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.historico = historico;
    }

    public Integer getId() {
        return id;
    }

    @Override
    public List<String> getDadosPaciente() {
        return Arrays.asList(nome, cpf);
    }

    @Override
    public List<String> getHistoricoMedico(Profissional profissional) {
        return Arrays.asList(historico);
    }
}
