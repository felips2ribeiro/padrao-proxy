package padroesestruturais.proxy;

public class Main {
    public static void main(String[] args) {
        BD.addProntuario(new Prontuario(1, "Vitor", "111.111.111-11", "Hipertensao"));
        BD.addProntuario(new Prontuario(2, "Felipe", "222.222.222-22", "Diabetes tipo 2"));

        Profissional medico = new Profissional("Marco Antonio", true);
        Profissional recepcionista = new Profissional("Joana", false);

        ProntuarioProxy proxy = new ProntuarioProxy(1);

        System.out.println("Dados do paciente: " + proxy.getDadosPaciente());
        System.out.println("Historico (medico): " + proxy.getHistoricoMedico(medico));

        try {
            proxy.getHistoricoMedico(recepcionista);
        } catch (IllegalArgumentException e) {
            System.out.println("Acesso negado: " + e.getMessage());
        }
    }
}
