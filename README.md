# desafio-projectdata

Solução em **Java** para o desafio prático de manipulação de dados no estilo **Iniflex / Gupy**: uma lista de funcionários (nome, data de nascimento, função e salário) é carregada, alterada e consultada com `List`, `Map`, streams e `BigDecimal`, com saída no **padrão brasileiro** (data `dd/MM/yyyy` e valores com milhar `.` e decimal `,`).

## O que o desafio pede (e o que este projeto faz)

A classe `com.app.App` executa, em sequência, os pontos do enunciado:

| Item | Descrição |
|------|-----------|
| **3.1** | Inserir todos os funcionários da tabela do desafio, na mesma ordem. |
| **3.2** | Remover o funcionário **João** da lista. |
| **3.3** | Imprimir todos os dados: data em `dd/mm/aaaa` e valores formatados (milhar ponto, decimal vírgula). |
| **3.4** | Aplicar **10% de aumento** em todos os salários. |
| **3.5** | Agrupar por função em um **`Map<String, List<Employee>>`**. |
| **3.6** | Imprimir os funcionários **agrupados por função**. |
| **3.8** | Listar quem faz aniversário nos **meses 10 e 12**. |
| **3.9** | Exibir o funcionário **mais velho** (nome e idade). |
| **3.10** | Ordenar e imprimir a lista em **ordem alfabética** por nome. |
| **3.11** | Imprimir o **total** dos salários. |
| **3.12** | Para cada um, quantos **salários mínimos** equivalem ao salário, usando **R$ 1.212,00** por mínimo. |

O `App` não inclui um passo “3.7”; a sequência pula de **3.6** para **3.8**, como no enunciado típico do desafio.

## Requisitos

- **Java 21** (`maven.compiler.release` no `pom.xml`)
- **Maven 3.x**

## Como executar

Na raiz do projeto:

```bash
mvn -q compile
java -cp target/classes com.app.App
```

## Testes

```bash
mvn test
```

## Estrutura do código

| Caminho | Papel |
|---------|--------|
| `src/main/java/com/app/App.java` | `main`: sequência dos itens do desafio. |
| `src/main/java/com/app/entity/Person.java` | Pessoa: nome, data de nascimento (`LocalDate`), idade com `Period`. |
| `src/main/java/com/app/entity/Employee.java` | Funcionário: estende `Person`, função e salário (`BigDecimal`). |
| `src/main/java/com/app/util/DateUtil.java` | Leitura/exibição de datas em formato brasileiro. |
| `src/main/java/com/app/util/CurrencyUtil.java` | Formatação monetária no padrão BR. |
| `src/main/java/com/app/util/EmployeePrinter.java` | Tabelas no console e impressão agrupada. |

---

**Maven:** `com.app:desafio-projectdata:1.0-SNAPSHOT`
