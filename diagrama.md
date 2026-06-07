```mermaid
classDiagram
    class IProntuario {
        <<interface>>
        +getDadosPaciente() List~String~
        +getHistoricoMedico(Profissional) List~String~
    }

    class Prontuario {
        -Integer id
        -String nome
        -String cpf
        -String historico
        +getDadosPaciente() List~String~
        +getHistoricoMedico(Profissional) List~String~
    }

    class ProntuarioProxy {
        -Prontuario prontuario
        -Integer id
        +getDadosPaciente() List~String~
        +getHistoricoMedico(Profissional) List~String~
    }

    class Profissional {
        -String nome
        -boolean medico
        +getNome() String
        +isMedico() boolean
    }

    class BD {
        +addProntuario(Prontuario) void
        +getProntuario(int) Prontuario
    }

    Prontuario ..|> IProntuario
    ProntuarioProxy ..|> IProntuario
    ProntuarioProxy --> Prontuario
    Prontuario --> BD
```
