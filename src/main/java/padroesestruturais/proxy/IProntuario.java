package padroesestruturais.proxy;

import java.util.List;

public interface IProntuario {
    List<String> getDadosPaciente();
    List<String> getHistoricoMedico(Profissional profissional);
}
