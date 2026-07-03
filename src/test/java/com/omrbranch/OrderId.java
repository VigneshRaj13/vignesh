package com.omrbranch;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderId {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.omrbranch.com/");
	driver.findElement(By.id("email")).sendKeys("vigneshkumar13112@gmail.com");
	driver.findElement(By.id("pass")).sendKeys("Vignesh@1311");
	driver.findElement(By.xpath("//button[text()='Login']")).click();
	WebElement welcomeText = driver.findElement(By.xpath("//a[@data-testid='username']"));
    System.out.println(welcomeText.getText());
    driver.findElement(By.id("search")).sendKeys("nuts",Keys.ENTER);
    WebElement searchText = driver.findElement(By.xpath("//h5[contains(text(),'Search Result')]")); 
    System.out.println(searchText.getText());
    driver.findElement(By.xpath("(//a[text()='Add'])[1]")).click();
    driver.findElement(By.id("cart-24")).click();
    WebElement goToCart = driver.findElement(By.xpath("//a[contains(text(),' Go To Cart')]"));
    WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(30));
    //w.until(ExpectedConditions.elementToBeClickable(goToCart)).click();
    Thread.sleep(3000);
    goToCart.click();
    WebElement myCart = driver.findElement(By.xpath("//h5[text()='My Cart']"));
    System.out.println(myCart.getText());
    WebElement deliveryAdd = driver.findElement(By.xpath("//div[text()='Delivery Address']"));
    System.out.println(deliveryAdd.getText());
    driver.findElement(By.xpath("//div[@data-toggle='modal']")).click();
	WebElement address = w.until(ExpectedConditions.visibilityOfElementLocated(By.id("address_type")));
    Select s = new Select(address);
    s.selectByVisibleText("Home ");
    driver.findElement(By.xpath("//input[@placeholder='First name*']")).sendKeys("vignesh");
    driver.findElement(By.xpath("//input[@placeholder='Last name*']")).sendKeys("kumar");
    driver.findElement(By.name("mobile")).sendKeys("7708565957");
    driver.findElement(By.name("apartment")).sendKeys("4/321");
    driver.findElement(By.name("address")).sendKeys("batlagundu");
    WebElement state = driver.findElement(By.name("state"));
    Select s1 = new Select(state);
    s1.selectByIndex(35);
    WebElement city = driver.findElement(By.name("city"));
    Select s5 = new Select(city);
    s5.selectByValue("3703");
    driver.findElement(By.name("zipcode")).sendKeys("624202");
    driver.findElement(By.xpath("(//button[text()='Save'])[3]")).click();
    Thread.sleep(3000); 
	WebElement payment = driver.findElement(By.id("payment_type"));
    Select s2 = new Select(payment);
    s2.selectByValue("debit_card");
    driver.findElement(By.xpath("//label[text()=' Visa ']")).click();
    driver.findElement(By.name("card_no")).sendKeys("5555555555552222");
    WebElement month = driver.findElement(By.id("month"));
    Select s3 = new Select(month);
    s3.selectByValue("June");
    WebElement year = driver.findElement(By.id("year"));
    Select s4 = new Select(year);
    s4.selectByValue("2030");
    driver.findElement(By.name("cvv")).sendKeys("322");
    driver.findElement(By.id("placeOrder")).click();
    driver.findElement(By.id("email")).sendKeys("vigneshkumar13112@gmail.com");
	driver.findElement(By.id("pass")).sendKeys("Vignesh@1311");
	driver.findElement(By.xpath("//button[text()='Login']")).click();
	driver.findElement(By.xpath("//a[@data-testid='username']")).click();
	driver.findElement(By.xpath("//a[text()='My Account']")).click();
    driver.findElement(By.id("v-pills-orders-tab")).click();
    Thread.sleep(3000);
    WebElement orderNo = driver.findElement(By.xpath("//p[@data-testid='order_no1']"));
    String text = orderNo.getText();
    System.out.println(text);
    driver.quit();
    }
 private void git() {
System.out.println("git");
}
 private void hub() {
System.out.println("hub");
}
}
