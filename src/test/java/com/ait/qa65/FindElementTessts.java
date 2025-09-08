package com.ait.qa65;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class FindElementTessts {

    WebDriver driver;

    @BeforeMethod
    public void setUP(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://icarro-v1.netlify.app");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
    @Test
    public void findElementByTagName(){
        //find element by tag name
        WebElement element = driver.findElement(By.tagName("h1"));
        System.out.println(element.getText());

        WebElement element1 = driver.findElement(By.tagName("a"));
        System.out.println(element1.getText());

        //find list of elements by tag name
        List<WebElement> elements = driver.findElements(By.tagName("a"));
        System.out.println(elements.size());
        System.out.println(elements.isEmpty());

    }
    @Test
    public void sampleElementById(){
        WebElement city = driver.findElement(By.id("city"));
        //by class name
        driver.findElement(By.className("header"));

        //by link text
        WebElement letCarWork = driver.findElement(By.linkText("Let car work"));
        System.out.println(letCarWork.getText());

        driver.findElement(By.partialLinkText("Let"));
    }
    @Test
    public void findElementCssSelector(){
        //id -> css(#)
        driver.findElement(By.cssSelector("#root"));
        //className -> css(.)
        driver.findElement(By.cssSelector(".header"));
        //tagName===css
        driver.findElement(By.cssSelector("h1"));

        //[attr='value'] - полное совпадение
        driver.findElement(By.cssSelector("[href='/let-car-work']"));
        //contains -> * - частичное совпадение
        driver.findElement(By.cssSelector("[href*='car']"));

        //start -> ^
        driver.findElement(By.cssSelector("[href^='/le']"));

        //end ->$
        driver.findElement(By.cssSelector("[href$='work']"));
        //tag + id
        driver.findElement(By.cssSelector("input#city"));

        driver.findElement(By.cssSelector("div.search-card"));
    }
    //      //*[@attr='value']
    @Test
    public void findElementByXpath(){
        //tag -> //tag
        driver.findElement(By.xpath("//h1"));
        //id -> xpath-> //*[@attr='value']
        driver.findElement(By.xpath("//*[@id='root']"));
        //className -> xpath -> //*[@class='value']
        driver.findElement(By.xpath("//div[@class='search-container']"));
        driver.findElement(By.xpath("//h2[contains(.,'Yalla')]"));
        //eql -> xpath -> //*[text()='FullText']
        driver.findElement(By.xpath("//h2[text()='Type your data and hit Yalla!']"));
        driver.findElement(By.xpath("//h2[.='Type your data and hit Yalla!']"));
        //start-> //*[starts-with(@attr,'Text')]
        driver.findElement(By.xpath("//label[starts-with(@for,'city')]"));

        //move up
        driver.findElement(By.xpath("//a[@class='navigation-link active']/.."));
        driver.findElement(By.xpath("//h1/parent::*"));
        driver.findElement(By.xpath("//h1/.."));

        //ancestor
        driver.findElement(By.xpath("//h1/ancestor::*")); //all
        driver.findElement(By.xpath("//h1/ancestor::div")); //two options
        driver.findElement(By.xpath("//h1/ancestor::div[3]")); //one option
        //following-sibling
        driver.findElement(By.xpath("//h1/following-sibling::form"));

        //preciding-sibling
        driver.findElement(By.xpath("//h2/preceding-sibling::*"));



    }
}
