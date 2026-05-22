import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    /*
    1. Открыть браузер на странице  https://www.saucedemo.com/ !!!!!
    2. В поле username ввести значение standard_user !!!!
    3. Поле password оставить пустым !!!!
    4. Нажать кнопку Login !!!!
    5. Проверить, что сообщение об ошибке соотвествует Epic sadface: Password is required
    6. Закрыть браузер !!!!
     */

    @Test
    public void test() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("");
        driver.findElement(By.id("login-button")).click();

        String errorMessage = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        Assert.assertEquals(errorMessage, "Epic sadface: Password is required");

        driver.quit();
    }
}
