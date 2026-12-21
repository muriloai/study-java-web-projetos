# Conversor de Temperatura | Servlet Java com Testes Selenium

Aplicação web Java com HTML e Servlet puro (sem frameworks adicionais) para conversão entre Celsius e Fahrenheit, acompanhada de testes funcionais automatizados com Selenium WebDriver.

## O que o projeto demonstra

- **Página HTML com formulário**  
  Campo de seleção (`<select>`) para escolher entre `Celsius para Fahrenheit` e `Fahrenheit para Celsius`, campo de texto para o valor e botão de envio.

- **Servlet Java (`ConversorServlet`)**  
  Recebe os parâmetros via `POST`, aplica as fórmulas `F = ((C * 9) / 5) + 32` e `C = ((F - 32) * 5) / 9` e retorna uma página HTML com o resultado.

- **Testes funcionais com Selenium (`ConversorSeleniumTest.java`)**  
  1. `deveConverterCelsiusParaFahrenheit`  
     Converte `100` de Celsius para Fahrenheit e valida o resultado `212`.

  2. `deveConverterFahrenheitParaCelsius`  
     Converte `212` de Fahrenheit para Celsius e valida o resultado `100`.

## Estrutura desta pasta

- **Projeto Eclipse**  
  [Projeto/](Projeto/) (projeto web dinâmico `ConversorTemperatura`).

- **Classe de testes Selenium**  
  [ConversorSeleniumTest.java](ConversorSeleniumTest.java)

- **Configuração Maven e Jetty**  
  [pom.xml](pom.xml)

## Evidência dos testes

![Execução dos testes Selenium](print_tests.png)

## Como executar no Eclipse

1. Importe `ConversorTemperatura` no Eclipse (`File -> Import -> Maven -> Existing Maven Projects`).
2. Execute o servidor com `Run As -> Maven build...` usando o goal `jetty:run`.
3. Com o servidor ativo em `http://localhost:8080/ConversorTemperatura/`, clique com o botão direito em [ConversorSeleniumTest.java](ConversorSeleniumTest.java) e escolha `Run As -> JUnit Test`.
