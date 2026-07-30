# Portal de Recursos Humanos EBAC

Sistema de registro de ponto eletrônico desenvolvido como desafio do curso **Especialista em Java** da **EBAC** por **Higor Beleza**.

## Funcionalidades

- Cadastro de funcionários em 5 categorias: Gerente, Coordenador, Analista, Assistente e Estagiário
- Listagem e busca de funcionários por ID
- Remoção de funcionários
- Registro de ponto (entrada/saída) com validações de horário
- Listagem de registros por funcionário
- Cálculo automático de horas trabalhadas e horas extras

## Regras de Negócio

| Cargo | Bate Ponto? | Limite Hora Extra (h) |
|-------|:-----------:|:---------------------:|
| Gerente | Não | 0 |
| Coordenador | Sim | 5 |
| Analista | Sim | 3 |
| Assistente | Sim | 3 |
| Estagiário | Não | 0 |

- Entrada mínima: 06:00
- Saída máxima: 22:00
- Saída deve ser posterior à entrada
- Desconto automático de 1 hora de almoço
- Jornada base de 8 horas

## Tecnologias

- **Java 21** (JDK 21)
- Console (CLI) — sem frameworks ou dependências externas
- Armazenamento em memória (`ArrayList`)

## Como executar

```bash
# Compilar
javac -d out src/**/*.java src/Main.java

# Executar
java -cp out Main
```

Ou apenas abra o projeto no IntelliJ IDEA e execute a classe `Main`.

## Estrutura do Projeto

```
src/
├── Main.java                          # Classe principal com menu interativo
├── model/
│   ├── Funcionario.java               # Classe abstrata base
│   ├── Gerente.java                   # Não bate ponto
│   ├── Coordenador.java               # Limite de 5h extras
│   ├── Analista.java                  # Limite de 3h extras
│   ├── Assistente.java                # Limite de 3h extras
│   ├── Estagiario.java                # Não bate ponto
│   └── RegistroPonto.java             # Modelo de registro de ponto
└── service/
    ├── FuncionarioService.java        # CRUD de funcionários em memória
    └── RegistroService.java           # Validação e armazenamento de pontos
```
