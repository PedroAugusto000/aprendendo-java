# Aulão

## 1. Modificadores de acesso

- **`private`**: acesso apenas para a própria classe
- **(default)**: acesso para a própria classe + classes do mesmo pacote
- **`protected`**: acesso para a própria classe + classes do mesmo pacote + subclasses em outro pacote (respeitando a herança)
- **`public`**: qualquer classe que consiga referenciar o membro

## 2. Modificadores de comportamento

### `static`
O membro pertence à classe e não individualmente a cada instância.

### `final`
Possui três aplicações importantes:

1. **Em variáveis**: impede que a variável receba outra atribuição
2. **Em métodos**: impede que subclasses sobrescrevam o método
3. **Em classes**: impede que outra classe herde dela

> **OBS:** `final` ≠ imutável. Podemos ainda mexer no conteúdo de uma `List`, mas não podemos alterar a sua referência.

## 3. Classe abstrata

`abstract` significa abstrato e pode ser utilizado em métodos e classes.

- Uma classe abstrata **não pode ser instanciada diretamente**: `Classe classe = new Classe();`
  - Ela serve como estrutura para outras classes
- Um método abstrato apenas declara uma operação, sem apresentar sua implementação
  - Uma classe concreta que herdar dela precisa implementar o método
- Uma classe abstrata pode ter métodos, atributos e construtores normalmente

## 4. `synchronized`

Controla o acesso simultâneo a determinadas regiões de código utilizando *locks*.

- Imagine duas threads tentando executar o mesmo código simultaneamente → o `synchronized` não deixa executar ao mesmo tempo.
- É uma ferramenta de proteção, mas **não elimina 100% dos problemas de concorrência**.

## 5. `volatile`

Indica que leituras e escritas naquela variável devem respeitar as regras de visibilidade entre threads.

```java
private volatile boolean ativo = true;
```

- Imagine uma thread modificando `ativo` e outra consultando seu valor.
- O `volatile` ajuda a garantir que a alteração seja visível para as outras threads.

> **Pegadinha:** `volatile` não torna operações compostas, como `contador++`, atomicamente seguras.

## 6. `sealed` e `non-sealed`

- **`sealed`**: permite controlar quais classes podem herdar de uma classe ou implementar uma interface

  ```java
  public sealed class Pagamento permits Pix, Cartao { ... }
  ```

- **`non-sealed`**: permite que uma classe filha de uma cadeia `sealed` volte a permitir a herança sem essa restrição específica

  ```java
  public non-sealed class Pix extends Pagamento
  ```

## 7. Tipos de classes e estrutura Java

- **Classe concreta**: classe tradicional que você instancia normalmente
- **Classe abstrata**: não pode ser instanciada diretamente e pode fornecer uma estrutura comum para subclasses
- **Interface**: define um contrato que classes podem implementar
  - Uma classe pode implementar várias interfaces
- **Enum**: representa um conjunto fixo de constantes
- **Record**: classe voltada para transportar dados com menos código repetitivo
  - Cria construtor canônico, getters, `equals`, `hashCode`, `toString`
  - São imutáveis quanto aos seus componentes: valores não podem ser reatribuídos após a construção

## 8. Classes de nível superior

Quando você declara uma classe diretamente em um arquivo Java, sem estar dentro de outra classe, ela só pode ser:

```java
public class Person {}
// OU
class Person {}
```

- Ou seja: **não podem ser `private` ou `protected`** (mas esses modificadores podem ser usados em classes internas)

## 9. Atributos e métodos em interface

Atributos em interface são implicitamente `public static final`.

Interfaces também permitem os seguintes tipos de método:

- `default void testar()`: oferece uma implementação herdável (opcional)
- `static void validar()`: o método pertence à interface
- `private void auxiliar()`: auxilia outros métodos da própria interface

## Adicional

- **Overloading (sobrecarga)**: métodos com o mesmo nome, mas com parâmetros diferentes
- **Overriding (sobrescrita)**: uma subclasse fornece sua própria implementação de um método herdado