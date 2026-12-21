# Forum Gamificado | Fórum Web com Servlets, JSP, JDBC e Selenium

Aplicação web de fórum com sistema de gamificação por pontos utilizando Java, Servlets, JSP e JDBC puro, acompanhada de testes funcionais automatizados com Selenium WebDriver.

## O que o projeto demonstra

- **Autenticação e Cadastro (`LoginServlet` e `CadastroServlet`)**  
  Cadastro de usuários e login com controle de sessão (`HttpSession`).

- **Tópicos e Comentários (`TopicosServlet` e `TopicoDetalheServlet`)**  
  Listagem de tópicos, criação de novos tópicos (`+10 pontos`), visualização de detalhes e envio de comentários (`+3 pontos`).

- **Ranking de Usuários (`RankingServlet`)**  
  Exibição da classificação ordenada por pontuação decrescente.

- **Testes funcionais com Selenium (`ForumSeleniumTest.java`)**  
  1. `deveCadastrarEFazerLogin`  
     Cadastra um usuário e valida o login com redirecionamento para os tópicos.

  2. `deveCriarTopicoEAdicionarComentario`  
     Cria um tópico, abre os detalhes e publica um comentário.

  3. `deveAtualizarPontuacaoNoRanking`  
     Valida no ranking que o usuário acumulou `13` pontos após criar 1 tópico e 1 comentário.

## Estrutura desta pasta

- **Projeto Eclipse**  
  [Projeto/](Projeto/) (contendo Models, DAO JDBC, Servlets e páginas JSP).

- **Script SQL**  
  [schema.sql](schema.sql)

- **Classe de testes Selenium**  
  [ForumSeleniumTest.java](ForumSeleniumTest.java)

- **Configuração Maven e Jetty**  
  [pom.xml](pom.xml)

## Como executar no Eclipse

1. Importe `ForumGamificado` no Eclipse (`File -> Import -> Maven -> Existing Maven Projects`).
2. Execute o servidor com `Run As -> Maven build...` usando o goal `jetty:run`.
3. Com o servidor ativo em `http://localhost:8080/ForumGamificado/`, clique com o botão direito em [ForumSeleniumTest.java](ForumSeleniumTest.java) e escolha `Run As -> JUnit Test`.
