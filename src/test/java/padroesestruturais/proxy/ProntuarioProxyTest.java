package padroesestruturais.proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ProntuarioProxyTest {

    @BeforeEach
    void setUp() {
        BD.addProntuario(new Prontuario(1, "Vitor", "111.111.111-11", "Hipertensao"));
        BD.addProntuario(new Prontuario(2, "Felipe", "222.222.222-22", "Diabetes tipo 2"));
    }

    @Test
    void deveRetornarDadosPaciente() {
        ProntuarioProxy proxy = new ProntuarioProxy(1);
        assertEquals(Arrays.asList("Vitor", "111.111.111-11"), proxy.getDadosPaciente());
    }

    @Test
    void deveRetornarHistoricoParaMedico() {
        Profissional medico = new Profissional("Marco Antonio", true);
        ProntuarioProxy proxy = new ProntuarioProxy(2);
        assertEquals(Arrays.asList("Diabetes tipo 2"), proxy.getHistoricoMedico(medico));
    }

    @Test
    void deveNegarHistoricoParaNaoMedico() {
        try {
            Profissional recepcionista = new Profissional("Joana", false);
            ProntuarioProxy proxy = new ProntuarioProxy(1);
            proxy.getHistoricoMedico(recepcionista);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Profissional nao autorizado", e.getMessage());
        }
    }
}
