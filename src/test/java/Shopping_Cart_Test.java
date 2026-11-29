import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Shopping_Cart_Test {

    @Test
    public void test() {

    }

    WebDriver driver;

    @BeforeEach
    public void startDriver() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();


    }

    @AfterEach
    public void closeDriver() {
        driver.quit();
    }

    int a = 0;

    @Test
    @DisplayName("test1")
    public void Products() {
        List<WebElement> itemsName = driver.findElements(By.xpath("//button[text()='Add to cart']"));
        driver.findElement(By.xpath("//button[text()='Add to cart']"));
        for (int i = 0; i < itemsName.size(); i++) {
            i++;
            a = i;
        }
        if (a == 5)
            System.out.println("יש 6 פריטים זמינים לקניה ");
        else
            System.out.println("שגיעה אין 6 פריטים לקניה בעגלה");
    }

    @Test
    @DisplayName("test2")
    public void wagon() throws InterruptedException {
        int  b=0;

        for (int i = 0; i < 3; i++) {
            driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
        }
        System.out.println("נוספו 3 פרטים לעגלה");
        Thread.sleep(1000);

        driver.findElement(By.xpath(" //a[@class='shopping_cart_link']")).click();
        Thread.sleep(1000);

        // בדיקה שניכנס 3 פריטים לעגלה
        List<WebElement> itemsName = driver.findElements(By.xpath("//button[text()='Remove']"));
        driver.findElement(By.xpath("//button[text()='Remove']"));

            for (int i = 0; i < itemsName.size(); i++) {
                i++;
                b = i;
            }
            if (b == 3)
                System.out.println("יש 3 פריטים בעגלה ");
            else
                System.out.println("שגיעה אין יש 3 פריטים בעגלה");
//        הסירי את הפריטים בעגלה
        for (int i = 0; i <3 ; i++) {


        driver.findElement(By.xpath("//button[text()='Remove']")).click();
            Thread.sleep(1000);}
//        בדיקה שהפריטים הוסרו מהעגלה
            itemsName= driver.findElements(By.xpath("//button[text()='Remove']"));

           if (itemsName.size()==0)
               System.out.println("אין פריטים בעגלה");
           else
               System.out.println("שגיעה יש פריטי בעגלה");
        }

    @Test
    @DisplayName("test3")
    public void price_name()  {
//        הציגי לכל פריט את מחירו

        List<WebElement> name = driver.findElements(By.xpath("//div[@class ='inventory_item_name ']"));
        List<WebElement> price_1 = driver.findElements(By.xpath("//div[@class = 'inventory_item_price']"));

//        driver.findElement(By.className("class='inventory_item_name'"));
//        driver.findElement(By.className("class='inventory_item_price'"));
        for (int i = 0; i <name.size() ; i++) {
            System.out.println((name.get(i)).getText()+(price_1.get(i)).getText());


        }
    }




    }








