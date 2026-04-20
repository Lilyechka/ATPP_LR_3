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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ThirdTestTest {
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

  public void waitForWindow(int timeout) {
    try {
      Thread.sleep(timeout);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }
 

  @ParameterizedTest
  @CsvSource({
          "2910, 4244, dv-1cn, dv-1an, 2021",
          "1098, 5252, dv-1cn, dv-1an, 2021"
  })
  public void thirdTest(String amountStr, String costStr, String fuelStr,
                        String entityStr, String yearStr) {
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

    waitForWindow(100);

    assertEquals("1х50", driver.findElement(By.id("b-2n")).getText());
    assertEquals("10%", driver.findElement(By.id("a-2n")).getText());
  }
}
