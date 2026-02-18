package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class JavaExecuterForScrolling {
    public static void main(String[] args) throws InterruptedException {
        int sum=0;
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
         //scrolling
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(3000);
         //scrolling till end of page
        js.executeScript("document.querySelector(\".tableFixHead\").scrollTop=5000");


       List<WebElement> values=driver.findElements(By.xpath("//div[@class='tableFixHead']//td[4]"));
//       for(int i=0; i<values.size(); i++)
//       {
//           sum=sum+Integer.parseInt(values.get(i).getText());
//       }
        for(WebElement value: values)
        {
            sum=sum+Integer.parseInt(value.getText());
        }
        System.out.println(sum);


    }
}
