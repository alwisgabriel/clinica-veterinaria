# clinica-veterinaria

Atividade 01 de POO em Java: sistema de console da clínica veterinária **PetVida**.

## Requisitos
- Java 17 ou superior

## Como executar
**IntelliJ:** abra a pasta do projeto e rode a classe `br.com.petvida.Main`.

**Terminal:**
```bash
javac -d out src/br/com/petvida/*.java
java -cp out br.com.petvida.Main
```

## Classes
| Classe | Descrição |
|---|---|
| `Porte` | Enum com o porte do cachorro e o adicional da consulta |
| `Tutor` | Dono dos animais |
| `Animal` | Classe abstrata base |
| `Cachorro` / `Gato` | Herdam de `Animal` |
| `Consulta` | Atendimento com data, motivo e valor |
| `Clinica` | Cadastra tutores, registra consultas e calcula o faturamento |
| `Main` | Executa o roteiro da atividade |

As respostas das perguntas de fixação estão em [RESPOSTAS.md](RESPOSTAS.md).

## Prints
![Execução](prints/01-execucao.png)
![Estrutura](prints/02-estrutura.png)
