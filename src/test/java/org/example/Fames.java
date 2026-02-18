package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Fames {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/droppable/");

        System.out.println("frame size is: " +  driver.findElements(By.xpath("//iframe")).size());

        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));
        // take control of frame
        driver.switchTo().frame(0);// switch frame by index first ...examples there are multiple frames so you can switch framework as per your requirement.
        //you can switch frame index, as i switch first index of frame to be executed.
        WebElement source= driver.findElement(By.id("draggable"));
        WebElement target=driver.findElement(By.id("droppable"));
        Actions a= new Actions(driver);
        a.dragAndDrop(source, target).build().perform();
        driver.switchTo().defaultContent(); // comes back to normal window




    }
}
