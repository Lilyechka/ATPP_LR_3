package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CrossTest {
  private WebDriver driver;
  private Map<String, Object> vars;
  JavascriptExecutor js;

  @BeforeAll
  static void setUpClass(){
    WebDriverManager.edgedriver().setup();
  }

  @BeforeEach
  public void setUp() {
    driver = new EdgeDriver();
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
  @ValueSource(strings = {"edge", "edge"})
  public void thirdTest(String browserName) {
    driver = WebDriverManager.getInstance(browserName).create();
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

    driver.findElement(By.id("dv-1cn")).click();
    driver.findElement(By.id("dv-1an")).click();
    driver.findElement(By.id("amountn")).click();

    WebElement amount = driver.findElement(By.id("amountn"));
    amount.clear();
    amount.sendKeys("2910");

    driver.findElement(By.id("costn")).click();
    WebElement cost = driver.findElement(By.id("costn"));
    cost.clear();
    cost.sendKeys("4244");
    {
      WebElement dropdown = driver.findElement(By.id("yearn"));
      dropdown.findElement(By.xpath("//option[. = 2021]")).click();
    }
    driver.findElement(By.name("button")).click();

    waitForWindow(100);

    assertEquals("1х50", driver.findElement(By.id("b-2n")).getText());
    assertEquals("10%", driver.findElement(By.id("a-2n")).getText());
  }
}
