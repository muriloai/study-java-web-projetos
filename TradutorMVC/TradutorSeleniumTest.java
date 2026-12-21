import static org.junit.Assert.assertEquals;

import java.time.Duration;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TradutorSeleniumTest {
    private WebDriver driver;
    private static final String BASE_URL = "http://localhost:8080/TradutorMVC/";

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

    @Test
    public void deveTraduzirPrimeiraPalavraExistente() {
        driver.findElement(By.id("palavra")).sendKeys("book");
        driver.findElement(By.id("traduzir")).click();

        String traducao = driver.findElement(By.id("traducao")).getText();
        assertEquals("livro", traducao);
    }

    @Test
    public void deveTraduzirSegundaPalavraExistente() {
        driver.findElement(By.id("palavra")).sendKeys("house");
        driver.findElement(By.id("traduzir")).click();

        String traducao = driver.findElement(By.id("traducao")).getText();
        assertEquals("casa", traducao);
    }

    @Test
    public void deveRetornarPropriaPalavraQuandoNaoExistirNoArquivo() {
        driver.findElement(By.id("palavra")).sendKeys("xyz123");
        driver.findElement(By.id("traduzir")).click();

        String traducao = driver.findElement(By.id("traducao")).getText();
        assertEquals("xyz123", traducao);
    }
}
