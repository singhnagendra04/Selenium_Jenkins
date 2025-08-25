package com.wiprojuly.fetchfromdatabase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.LoggerHelper;

public class TestDatabaseFetch {

    private static final Logger log = LoggerHelper.getLogger(TestDatabaseFetch.class);

    @Test
    public void readfromDBTest() throws ClassNotFoundException, SQLException, InterruptedException {

        // fetch the db url , password and username of the mysql db
        String dbURL = "jdbc:mysql://localhost:3306/2607wiprodb";
        String username = "root";
        String password = "admin";

        // Load the MySQL driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Create a connection to the database
        Connection con = DriverManager.getConnection(dbURL, username, password);

        // Create the statement object
        Statement st = con.createStatement();

        String query = "select * from person2";

        // Execute query and store results
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            String usrname = rs.getString("firstName");
            String paswd = rs.getString("lastName");

            // Setup Chrome driver
            ChromeOptions chromeOptions = new ChromeOptions();
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver(chromeOptions);

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            Thread.sleep(4000);
            log.info("Invoking the browser");

            // Enter username
            WebElement us1 = driver.findElement(By.xpath("//input[@name = 'username']"));
            log.info("Entering the username");
            us1.sendKeys(usrname);

            Thread.sleep(4000);

            // Enter password
            WebElement pwd1 = driver.findElement(By.xpath("//input[@name = 'password']"));
            log.info("Entering the password");
            pwd1.sendKeys(paswd);

            Thread.sleep(2000);

            // Click on login button
            WebElement loginbutton = driver.findElement(By.xpath("//button[@type = 'submit']"));
            loginbutton.click();

            Thread.sleep(2000);

            driver.quit(); // ✅ Close browser after each iteration
        }

        // Close DB connection
        con.close();
    }
}

