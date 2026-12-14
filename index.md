
# Trilha de Conhecimento

**Legenda de progresso:**

- ⚪ **Cinza:** Documentação feita
- 🟡 **Amarelo:** Flashcards feitos
- 🟢 **Verde:** Estudo concluído

---

## Fase 1: Fundamentos da linguagem

### Tópicos

- <span style="color: gray"><a href="docs/1. jdk-jre-jvm" style="color: gray">[ ] JDK, JRE, JVM: diferença e papel de cada um</a></span>

- [ ] Compilação (`javac`) e execução (`java`), bytecode
- [ ] Estrutura de um programa, pacotes e imports
- [ ] Tipos primitivos (`int`, `long`, `double`, `boolean`, `char` etc.), tamanhos e faixas
- [ ] Tipos de referência, `var` (inferência de tipo)
- [ ] Operadores, precedência, conversões (cast, promoção numérica)
- [ ] Estruturas de controle: `if`, `switch` (clássico e switch expressions), `for`, `while`, `do-while`, `break`/`continue`
- [ ] Arrays unidimensionais e multidimensionais
- [ ] `String`, `StringBuilder`, `StringBuffer`, *String Pool*, imutabilidade
- [ ] Wrappers, autoboxing/unboxing, cache de `Integer` (-128 a 127)
- [ ] Text blocks, `Math`, `Scanner`

## Fase 2: Orientação a Objetos (o núcleo de tudo)

### Tópicos

- <span style="color: gray"><a href="docs/2. classes-objetos-atributos-metodos-construtores" style="color: gray">[ ] Classes, objetos, atributos, métodos, construtores</a></span>
- [ ] `this`, `super`, encadeamento de construtores, blocos de inicialização
- [ ] Encapsulamento e modificadores de acesso (`public`, `protected`, *package-private*, `private`)
- [ ] Herança, polimorfismo (sobrecarga × sobrescrita), classes e métodos `abstract`
- [ ] Interfaces: métodos `default`, `static`, `private`, interfaces funcionais
- [ ] Abstract class × interface: quando usar cada uma
- [ ] `static` (atributos, métodos, blocos), `final` (variável, método, classe)
- [ ] Classes aninhadas: estáticas, internas, locais, anônimas
- [ ] `enum` (com atributos, métodos e interfaces)
- [ ] `record`, sealed classes/interfaces, *pattern matching* (`instanceof`, `switch`)
- [ ] `Object`: `equals`, `hashCode`, `toString`, `clone` e o contrato entre eles
- [ ] Composição × herança
- [ ] Os 4 pilares: abstração, encapsulamento, herança, polimorfismo

## Fase 3: Tratamento de exceções e I/O

### Tópicos

- [ ] Hierarquia: `Throwable` → `Error` / `Exception` → `RuntimeException`
- [ ] *Checked* × *unchecked*
- [ ] `try`/`catch`/`finally`, multi-catch, try-with-resources, `AutoCloseable`
- [ ] `throw` × `throws`, exceções customizadas
- [ ] Ordem dos blocos `catch` e comportamento do `finally` com `return`
- [ ] `java.io` (streams, readers/writers) e `java.nio.file` (`Path`, `Files`)
- [ ] Serialização (`Serializable`, `transient`, `serialVersionUID`)

## Fase 4: Generics e Collections Framework

### Tópicos

- [ ] Generics: classes, métodos e interfaces genéricas, *wildcards* (`? extends`, `? super`), regra PECS, *type erasure*
- [ ] Hierarquia: `Iterable` → `Collection` → `List` / `Set` / `Queue`; `Map` à parte
- [ ] Implementações e quando usar cada uma:
  - [ ] `ArrayList` × `LinkedList`
  - [ ] `HashSet`, `LinkedHashSet`, `TreeSet`
  - [ ] `HashMap`, `LinkedHashMap`, `TreeMap`, `Hashtable`
  - [ ] `ArrayDeque`, `PriorityQueue`
- [ ] Como o `HashMap` funciona por dentro (hash, buckets, colisões, treeificação, *load factor*, resize)
- [ ] `Comparable` × `Comparator`
- [ ] `Iterator`, `ConcurrentModificationException`, *fail-fast* × *fail-safe*
- [ ] `Collections`, `Arrays`, coleções imutáveis (`List.of`, `Map.of`)
- [ ] Complexidade (Big-O) das operações principais

## Fase 5: Programação funcional (Java 8+)

### Tópicos

- [ ] Expressões lambda e *method references*
- [ ] Interfaces funcionais: `Function`, `Predicate`, `Consumer`, `Supplier`, `BiFunction`, `UnaryOperator`
- [ ] Stream API: `filter`, `map`, `flatMap`, `reduce`, `collect`, `sorted`, `distinct`, `limit`, `skip`, `peek`
- [ ] Collectors: `groupingBy`, `partitioningBy`, `toMap`, `joining`, `counting`, `summingInt`
- [ ] Operações intermediárias × terminais, *lazy evaluation*
- [ ] Streams primitivos (`IntStream`) e *parallel streams* (e seus riscos)
- [ ] `Optional` (uso correto e más práticas)
- [ ] Date/Time API: `LocalDate`, `LocalDateTime`, `ZonedDateTime`, `Duration`, `Period`, `DateTimeFormatter`

## Fase 6: Concorrência e multithreading

### Tópicos

- [ ] `Thread`, `Runnable`, `Callable`, ciclo de vida da thread
- [ ] `synchronized`, `volatile`, `wait`/`notify`
- [ ] Java Memory Model: *happens-before*, visibilidade, atomicidade
- [ ] `java.util.concurrent`: `ExecutorService`, `Future`, `CompletableFuture`
- [ ] `ConcurrentHashMap`, `CopyOnWriteArrayList`, `BlockingQueue`
- [ ] `AtomicInteger`, `ReentrantLock`, `ReadWriteLock`, `CountDownLatch`, `Semaphore`, `CyclicBarrier`
- [ ] *Deadlock*, *livelock*, *starvation*, *race condition*
- [ ] Virtual Threads (Java 21) e *Structured Concurrency*

## Fase 7: JVM por dentro e gerenciamento de memória

### Tópicos

- [ ] Áreas de memória: *heap*, *stack*, *Metaspace*, *PC register*
- [ ] *Class loaders* e ciclo de carregamento
- [ ] Garbage Collector: gerações, *mark-sweep-compact*, G1, ZGC, Shenandoah
- [ ] Tipos de referência: *strong*, *soft*, *weak*, *phantom*
- [ ] `OutOfMemoryError`, `StackOverflowError` e suas causas
- [ ] JIT, otimizações, flags básicas (`-Xms`, `-Xmx`)
- [ ] Ferramentas: `jps`, `jstack`, `jmap`, VisualVM, JFR
- [ ] Reflection e Annotations (incluindo criar annotations próprias)
- [ ] Módulos (JPMS, `module-info.java`)

## Fase 8: Boas práticas, design e qualidade

### Tópicos

- [ ] Princípios SOLID, DRY, KISS, YAGNI
- [ ] Código limpo (*Clean Code*) e convenções de nomenclatura
- [ ] Padrões de projeto (GoF): Singleton, Factory, Abstract Factory, Builder, Strategy, Observer, Decorator, Adapter, Template Method
- [ ] Testes: JUnit 5, Mockito, TDD, testes parametrizados
- [ ] Imutabilidade, *defensive copy*, `equals`/`hashCode` corretos
- [ ] Build e dependências: Maven ou Gradle
- [ ] Git (fundamental para qualquer vaga)
- [ ] Logging (SLF4J + Logback)
