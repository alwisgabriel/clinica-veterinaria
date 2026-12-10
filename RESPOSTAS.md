# Respostas – Perguntas de Fixação

## 1. Por que a classe `Animal` é abstrata? O que acontece se fizer `new Animal(...)`?
Porque "animal" é um conceito genérico: não existe um animal que não seja de uma espécie concreta
(cachorro, gato...). Além disso, ela tem o método abstrato `emitirSom()`, que não tem como ser
implementado de forma genérica. Se tentarmos fazer `new Animal(...)`, o código **não compila**
(erro: `Animal is abstract; cannot be instantiated`).

## 2. Onde ocorre o polimorfismo no cálculo do valor da consulta?
No construtor de `Consulta`:

```java
this.valor = animal.calcularValorConsulta();
```

A variável `animal` é do tipo `Animal`, mas em tempo de execução o Java chama a versão do método
do objeto real: `Cachorro` (base + adicional do porte) ou `Gato` (base + 15 se não castrado).

## 3. Diferença entre sobrecarga e sobrescrita
- **Sobrecarga (overload):** mesmo nome de método/construtor com parâmetros diferentes, na mesma classe.
  Exemplo: os dois construtores de `Consulta`  `Consulta(animal, data, motivo)` e `Consulta(animal, motivo)`.
- **Sobrescrita (override):** a subclasse redefine um método herdado com a mesma assinatura.
  Exemplo: `emitirSom()` e `calcularValorConsulta()` em `Cachorro` e `Gato`, e `toString()` em `Tutor`.

## 4. Por que `valor` de `Consulta` não tem setter? Qual pilar isso protege?
Porque o valor deve ser sempre calculado pelas regras da clínica (`calcularValorConsulta()`) e não
pode ser alterado manualmente depois, evitando valores inconsistentes. Isso protege o
**encapsulamento**.

## 5. O que mudaria para a clínica atender coelhos?
Bastaria criar uma nova classe `Coelho extends Animal`, implementando `emitirSom()` e, se necessário,
sobrescrevendo `calcularValorConsulta()`. **Não é preciso alterar** `Consulta`, `Clinica` nem `Tutor`,
pois elas trabalham com o tipo genérico `Animal` (polimorfismo).
