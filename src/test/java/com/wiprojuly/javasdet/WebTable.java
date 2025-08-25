package com.wiprojuly.javasdet;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTable {

    public static void main(String[] args) {
        ChromeOptions chromeOptions = new ChromeOptions();
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/tables");
        
        driver.manage().window().maximize();
        
        // ✅ find all rows present in table1 body
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));
        int rowcount = rows.size();
        System.out.println("Row count: " + rowcount);
        
        // ✅ find all columns present in table1 header
        List<WebElement> cols = driver.findElements(By.xpath("//table[@id='table1']/thead/tr/th"));
        int colcount = cols.size();
        System.out.println("Column count: " + colcount);
        
        // ✅ get text of a specific cell from table2 (row 4, column 3)
        WebElement celltext = driver.findElement(By.xpath("//table[@id='table2']/tbody/tr[4]/td[3]"));
        String actualcelltext = celltext.getText();
        String expectedcelltext = "tconway@earthlink.net";
        
        if (actualcelltext.equalsIgnoreCase(expectedcelltext)) {
            System.out.println("The text matches");
        } else {
            System.out.println("The text does not match");
        }
        
        driver.quit();
    }
}
