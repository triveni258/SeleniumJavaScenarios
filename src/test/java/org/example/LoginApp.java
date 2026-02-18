package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class LoginApp extends jsonToMap {
    WebDriver driver;
    @Test(dataProvider="getData")
    public void login(HashMap<String, String> input) throws InterruptedException {
       driver= new ChromeDriver();
       driver.get(input.get("url"));
       driver.findElement(By.xpath("//textarea[@jsname=\"yZiJbe\"]")).sendKeys(input.get("value"));
      Thread.sleep(3000);
       List<WebElement> options= driver.findElements(By.cssSelector("li[class=\"sbct\"]"));
      for(WebElement option: options)
      {
          if(option.getText().equalsIgnoreCase("Selenium"))
          {
                option.click();
                break;
          }
      }

    }
    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String,String>> map= getJsonToMap(System.getProperty
                ("user.dir")+"/src/test/Data/JsonFile.json");
        return new Object[][] {{map.get(0)}};





    }
}
