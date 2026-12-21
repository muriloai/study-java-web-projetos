import static org.junit.Assert.assertTrue;

import java.time.Duration;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ForumSeleniumTest {
    private WebDriver driver;
    private static final String BASE_URL = "http://localhost:8080/ForumGamificado/";

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(BASE_URL);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void cadastrarELogar(String login, String nome, String email, String senha) {
        driver.findElement(By.id("linkCadastro")).click();
        driver.findElement(By.id("login")).sendKeys(login);
        driver.findElement(By.id("nome")).sendKeys(nome);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("senha")).sendKeys(senha);
        driver.findElement(By.id("cadastrar")).click();

        driver.findElement(By.id("login")).sendKeys(login);
        driver.findElement(By.id("senha")).sendKeys(senha);
        driver.findElement(By.id("entrar")).click();
    }

    @Test
    public void deveCadastrarEFazerLogin() {
        String login = "user_" + System.currentTimeMillis();
        cadastrarELogar(login, "Usuario Teste", login + "@email.com", "123456");

        assertTrue(driver.getTitle().contains("Topicos"));
    }

    @Test
    public void deveCriarTopicoEAdicionarComentario() {
        String login = "autor_" + System.currentTimeMillis();
        cadastrarELogar(login, "Autor Teste", login + "@email.com", "123456");

        driver.findElement(By.id("linkNovoTopico")).click();
        driver.findElement(By.id("titulo")).sendKeys("Duvida sobre Servlets");
        driver.findElement(By.id("conteudo")).sendKeys("Como configurar rotas em Java Web?");
        driver.findElement(By.id("publicar")).click();

        driver.findElement(By.linkText("Duvida sobre Servlets")).click();
        driver.findElement(By.id("comentario")).sendKeys("Use @WebServlet no seu Servlet.");
        driver.findElement(By.id("comentar")).click();

        String comentarios = driver.findElement(By.id("listaComentarios")).getText();
        assertTrue(comentarios.contains("Use @WebServlet no seu Servlet."));
    }

    @Test
    public void deveAtualizarPontuacaoNoRanking() {
        String login = "rank_" + System.currentTimeMillis();
        cadastrarELogar(login, "Ranking Teste", login + "@email.com", "123456");

        driver.findElement(By.id("linkNovoTopico")).click();
        driver.findElement(By.id("titulo")).sendKeys("Topico Gamificado");
        driver.findElement(By.id("conteudo")).sendKeys("Conteudo do topico.");
        driver.findElement(By.id("publicar")).click();

        driver.findElement(By.linkText("Topico Gamificado")).click();
        driver.findElement(By.id("comentario")).sendKeys("Primeiro comentario.");
        driver.findElement(By.id("comentar")).click();

        driver.findElement(By.id("voltarTopicos")).click();
        driver.findElement(By.id("linkRanking")).click();

        String tabela = driver.findElement(By.id("tabelaRanking")).getText();
        assertTrue(tabela.contains(login));
        assertTrue(tabela.contains("13"));
    }
}
