package padroesestruturais.proxy;

import java.util.HashMap;
import java.util.Map;

public class BD {

    private static Map<Integer, Prontuario> prontuarios = new HashMap<>();

    public static void addProntuario(Prontuario prontuario) {
        prontuarios.put(prontuario.getId(), prontuario);
    }

    public static Prontuario getProntuario(int id) {
        return prontuarios.get(id);
    }
}
