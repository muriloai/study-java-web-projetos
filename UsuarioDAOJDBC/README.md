# Usuario DAO JDBC | Acesso a dados com JDBC puro e testes DBUnit

Projeto Java utilizando JDBC puro (sem frameworks adicionais) para persistência da entidade `Usuario` no banco `coursera`, acompanhado de testes automatizados com DBUnit e JUnit.

## O que o projeto demonstra

- **Modelo e interface DAO (`Usuario.java` e `UsuarioDAO.java`)**  
  Define a entidade `Usuario` (`login`, `email`, `nome`, `senha`, `pontos`) e o contrato com `inserir`, `recuperar`, `adicionarPontos` e `ranking`.

- **Implementação JDBC (`UsuarioJdbcDAO.java`)**  
  Usa `Connection`, `PreparedStatement` e `ResultSet` com consultas parametrizadas para cada operação.

- **Testes com DBUnit (`UsuarioDAOTest.java`)**  
  1. `deveInserirUsuario`  
     Insere um novo usuário e compara a tabela resultante com `aposInsercao.xml` usando `Assertion.assertEquals`.

  2. `deveRecuperarUsuarioPorLogin`  
     Recupera um usuário pelo `login` e valida os campos retornados.

  3. `deveAdicionarPontosAoUsuario`  
     Soma pontos ao usuário e valida o valor atualizado via `ITable`.

  4. `deveRetornarRankingOrdenadoPorPontos`  
     Valida a ordenação decrescente por pontos (`ORDER BY pontos DESC`).

## Evidência dos testes

![Execução dos testes DBUnit](print_tests.png)

## Como executar no Eclipse

1. Importe `UsuarioDAOJDBC` no Eclipse (`File -> Import -> Maven -> Existing Maven Projects`).
2. Clique com o botão direito em [UsuarioDAOTest.java](src/test/java/dao/UsuarioDAOTest.java) e escolha `Run As -> JUnit Test`.
3. O teste usa banco em memória H2 em modo PostgreSQL com o mesmo script de [schema.sql](schema.sql) para rodar sem depender de servidor externo.
