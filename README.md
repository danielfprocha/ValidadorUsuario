# ValidadorUsuario

Atividade prática de **testes unitários em Java**. O projeto contém uma classe que valida dados de cadastro de usuário (nome, e-mail e senha) e uma suíte de testes com **JUnit 5** que verifica o comportamento dela, incluindo valores-limite e entradas nulas ou vazias.

## Regras de validação

A classe `ValidadorUsuario` tem três métodos, todos retornando `boolean`:

| Método | Regra para retornar `true` |
| --- | --- |
| `validarNomeUsuario(String nome)` | Não é nulo e tem entre **3 e 20 caracteres** |
| `validarEmail(String email)` | Não é nulo e segue o formato `usuario@dominio.extensao`, com letras, números, `_`, `.` e `-` e extensão de pelo menos 2 letras |
| `validarSenha(String senha)` | Não é nula, tem **8 ou mais caracteres** e contém **pelo menos uma letra e um número** (símbolos são permitidos) |

## Testes

A classe `ValidadorUsuarioTest` tem 13 métodos de teste, organizados por cenário:

| Validação | Cenários testados |
| --- | --- |
| Nome | Tamanho válido (incluindo os limites de 3 e 20 caracteres), muito curto, muito longo, nulo e vazio |
| E-mail | Formato válido, sem `@`, sem domínio ou com extensão de 1 letra, nulo e vazio |
| Senha | Válida, muito curta, sem números, sem letras, nula e vazia |

Os testes usam `@BeforeEach` para criar uma nova instância do validador a cada teste, `@DisplayName` para descrições legíveis e mensagens personalizadas nas asserções (`assertTrue` e `assertFalse`).

### Resultado

O arquivo [`testes14de14.jpeg`](testes14de14.jpeg) é uma captura de tela do VS Code mostrando o **100% de aproveitamento** dos testes. Esse número aparece no canto superior esquerdo da tela.

![Testes passando no VS Code](testes14de14.jpeg)

## Tecnologias

- **Java 17**
- **Maven** para build e gerenciamento de dependências
- **JUnit 5** (Jupiter API e Engine, versão 5.10.0)
- **Maven Surefire Plugin** (3.1.2) para executar os testes
- Expressões regulares (`String.matches`) para validar e-mail e senha

## Estrutura do projeto

```
ValidadorUsuario/
├── src/
│   ├── main/java/
│   │   └── ValidadorUsuario.java        # classe com as regras de validação
│   └── test/java/
│       └── ValidadorUsuarioTest.java    # testes unitários (JUnit 5)
├── pom.xml
├── testes14de14.jpeg                    # captura de tela dos testes passando
├── LICENSE
└── README.md
```

## Como executar os testes

Com o JDK 17+ e o Maven instalados:

```bash
# clonar o repositório
git clone https://github.com/danielfprocha/ValidadorUsuario.git
cd ValidadorUsuario

# executar os testes
mvn test
```
