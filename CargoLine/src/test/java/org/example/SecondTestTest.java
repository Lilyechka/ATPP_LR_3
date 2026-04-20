package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class SecondTestTest {
  private WebDriver driver;
  private Map<String, Object> vars;
  JavascriptExecutor js;

  @BeforeAll
  static void setUpClass(){
    WebDriverManager.chromedriver().setup();
  }

  @BeforeEach
  public void setUp() {
    driver = new ChromeDriver();
    js = (JavascriptExecutor) driver;
    vars = new HashMap<String, Object>();
  }

  @AfterEach
  public void tearDown() {
    driver.quit();
  }

  @ParameterizedTest
  @CsvSource({
          "3154, 10000, dv-2cn, dv-2an, dv-1bn, 2011",
          "3403, 14000, dv-2cn, dv-2an, dv-1bn, 2011"
  })
  public void secondTest(String amountStr, String costStr, String fuelStr,
                         String entityStr, String euro1Str, String yearStr) {
    driver.get("https://cargoline.com.ua/ua/tamozhennyij-kalkulyator.html");
    assertTrue(driver.findElement(By.id("dv-1cn")).isSelected());
    assertTrue(driver.findElement(By.id("dv-1an")).isSelected());
    {
      List<WebElement> elements = driver.findElements(By.cssSelector(".block-1b:nth-child(2) > .opacity"));
      assert(elements.size() > 0);
    }
    {
      String value = driver.findElement(By.id("yearn")).getAttribute("value");
      assertEquals("1", value);
    }
    {
      String value = driver.findElement(By.cssSelector(".block-4n select")).getAttribute("value");
      assertEquals("EUR", value);
    }

    driver.findElement(By.id(fuelStr)).click();
    driver.findElement(By.id(entityStr)).click();
    driver.findElement(By.id(euro1Str)).click();
    driver.findElement(By.id("amountn")).click();

    WebElement amount = driver.findElement(By.id("amountn"));
    amount.clear();
    amount.sendKeys(amountStr);

    driver.findElement(By.id("costn")).click();
    WebElement cost = driver.findElement(By.id("costn"));
    cost.clear();
    cost.sendKeys(costStr);

    {
      WebElement dropdown = driver.findElement(By.id("yearn"));
      dropdown.findElement(By.xpath("//option[. = "+yearStr+"]")).click();
    }
    driver.findElement(By.name("button")).click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    WebElement interestAmount = wait.until(ExpectedConditions
            .presenceOfElementLocated((By.id("b-2n"))));
    WebElement sumWithInterest = wait.until(ExpectedConditions
            .presenceOfElementLocated(By.id("a-2n")));

    assertEquals("10х75", interestAmount.getText());
    assertEquals("10%", sumWithInterest.getText());
  }
}
