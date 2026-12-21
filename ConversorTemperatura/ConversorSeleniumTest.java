import static org.junit.Assert.assertEquals;

import java.time.Duration;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ConversorSeleniumTest {
    private WebDriver driver;
    private static final String BASE_URL = "http://localhost:8080/ConversorTemperatura/";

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
    public void deveConverterCelsiusParaFahrenheit() {
        Select tipo = new Select(driver.findElement(By.id("tipo")));
        tipo.selectByValue("c_to_f");

        driver.findElement(By.id("valor")).sendKeys("100");
        driver.findElement(By.id("converter")).click();

        String resultado = driver.findElement(By.id("resultado")).getText();
        assertEquals("212", resultado);
    }

    @Test
    public void deveConverterFahrenheitParaCelsius() {
        Select tipo = new Select(driver.findElement(By.id("tipo")));
        tipo.selectByValue("f_to_c");

        driver.findElement(By.id("valor")).sendKeys("212");
        driver.findElement(By.id("converter")).click();

        String resultado = driver.findElement(By.id("resultado")).getText();
        assertEquals("100", resultado);
    }
}
