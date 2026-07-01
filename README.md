# Aula: Tipos Algébricos

Exemplos de código da aula sobre **tipos algébricos** (Algebraic Data Types — ADTs) em Scala 3, cobrindo `case class`, `sealed trait`, pattern matching e extratores.

## Estrutura

| Arquivo | Descrição |
|---|---|
| `CaseClass.scala` | Introdução a `case class`: criação, acesso a campos, igualdade estrutural e `copy` |
| `GuardPatterns.scala` | Pattern matching com **guard conditions** (`if`) para categorizar itens por preço |
| `List.scala` | Lista genérica imutável definida com `sealed trait` + `case object`/`case class`; operações de `sum` e `concat` por recursão estrutural |
| `PatternFlavors.scala` | Variedades de pattern matching: destructuring de variáveis, formas geométricas, listas (`head :: tail`), padrões aninhados |
| `Result.scala` | ADT `Result[T]` com casos `Success`, `Failure` e `Pending`; tratamento funcional de erros sem exceções |
| `Try.scala` | Uso de `scala.util.Try` para capturar exceções e retornar `Success`/`Failure` |
| `Tuple.scala` | Tuplas heterogêneas: coordenadas 2D e tupla mista; acesso via `._1`, `._2`, etc. |
| `Unapply.scala` | Extratores customizados com `apply`/`unapply` em objetos companheiros |

## Como executar

```bash
# Compilar
sbt compile

# Executar um main específico (exemplos)
sbt "runMain testPoint"
sbt "runMain runListSum"
sbt "runMain runAreaCalculations"
sbt "runMain runResultExample"

# REPL interativo
sbt console
```

