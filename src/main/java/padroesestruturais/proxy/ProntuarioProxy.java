package padroesestruturais.proxy;

import java.util.List;

public class ProntuarioProxy implements IProntuario {

    private Prontuario prontuario;
    private Integer id;

    public ProntuarioProxy(Integer id) {
        this.id = id;
    }

    @Override
    public List<String> getDadosPaciente() {
        if (this.prontuario == null) {
            this.prontuario = new Prontuario(this.id);
        }
        return this.prontuario.getDadosPaciente();
    }

    @Override
    public List<String> getHistoricoMedico(Profissional profissional) {
        if (!profissional.isMedico()) {
            throw new IllegalArgumentException("Profissional nao autorizado");
        }
        if (this.prontuario == null) {
            this.prontuario = new Prontuario(this.id);
        }
        return this.prontuario.getHistoricoMedico(profissional);
    }
}
