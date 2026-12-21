# Tradutor MVC | Aplicação Java Web com Servlets, JSP e Selenium

Aplicação web Java organizada em camadas MVC (Model, View e Controller) com Servlets, páginas JSP e leitura de dicionário em arquivo texto (22 pares inglês-português), acompanhada de testes funcionais com Selenium WebDriver.

## O que o projeto demonstra

- **Camada Model (`TradutorModel.java`)**  
  Lê os pares de tradução do arquivo `WEB-INF/palavras.txt` e devolve a tradução ou a própria palavra quando não encontrada.

- **Camada Controller (`TradutorServlet.java`)**  
  Recebe a palavra enviada via `POST`, aciona o modelo e encaminha os atributos para a página JSP.

- **Camada View (`index.jsp` e `resultado.jsp`)**  
  Formulário com campo de texto e botão `Traduzir`, além da página de resultado exibindo a tradução.

- **Testes funcionais com Selenium (`TradutorSeleniumTest.java`)**  
  1. `deveTraduzirPrimeiraPalavraExistente`  
     Traduz `book` para `livro`.

  2. `deveTraduzirSegundaPalavraExistente`  
     Traduz `house` para `casa`.

  3. `deveRetornarPropriaPalavraQuandoNaoExistirNoArquivo`  
     Envia `xyz123` e valida o retorno `xyz123`.

## Estrutura desta pasta

- **Projeto Eclipse**  
  [Projeto/](Projeto/) (contendo o código MVC e o arquivo `WEB-INF/palavras.txt`).

- **Classe de testes Selenium**  
  [TradutorSeleniumTest.java](TradutorSeleniumTest.java)

- **Configuração Maven e Jetty**  
  [pom.xml](pom.xml)

## Evidência dos testes

![Execução dos testes Selenium](print_tests.png)

## Como executar no Eclipse

1. Importe `TradutorMVC` no Eclipse (`File -> Import -> Maven -> Existing Maven Projects`).
2. Execute o servidor com `Run As -> Maven build...` usando o goal `jetty:run`.
3. Com o servidor ativo em `http://localhost:8080/TradutorMVC/`, clique com o botão direito em [TradutorSeleniumTest.java](TradutorSeleniumTest.java) e escolha `Run As -> JUnit Test`.
