package product_Master;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Product_Category {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {

		WebDriver C;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		C = new ChromeDriver();

		C.get("https://erp1.cal4care.com:4002/#/login");
		C.manage().window().maximize();
		Thread.sleep(2000);

		WebElement logInTab = C.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);

		WebElement sendOtp = C.findElement(By.id("send_otp_id"));
		sendOtp.click();
		Thread.sleep(1000);
		sendOtp.click();

		WebElement userName = C.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");

		WebElement passWord = C.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");

		sendOtp.click();
		C.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

		WebElement oTp = C.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		C.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		WebElement addButtonName = C.findElement(By.xpath("//*[@title='Add New Quotation']"));

		String name = addButtonName.getAttribute("title");
		System.out.println("AddButtonName = "+ name);
		
		WebElement productMaster = C.findElement(By.xpath("//*[@href='#/stock1']"));
		
		Actions a = new Actions(C);
		a.moveToElement(productMaster).build().perform();
		Thread.sleep(2000);
		
		WebElement productCategory = C.findElement(By.xpath("//*[@href='#/ProductCategory']"));
		productCategory.click();
		Thread.sleep(1000);
		
		WebElement addProductCategory = C.findElement(By.xpath("//*[@title='Add Product Category']"));
		addProductCategory.click();
		
		WebElement addButton1 = C.findElement(By.xpath("(//button[contains(text(),'Add')])[6]"));
		addButton1.click();
		
		WebElement productCategoryName = C.findElement(By.xpath("//*[@formcontrolname='add_ProductCategoryName']"));
		productCategoryName.sendKeys("Test Product 710");
		
		addButton1.click();
		
		WebElement productPrice = C.findElement(By.xpath("//*[@formcontrolname='add_PurchasePrice']"));
		productPrice.sendKeys("7");
		
		addButton1.click();
		
		String pageTitle = C.getTitle();
		System.out.println("Page Title = "+ pageTitle);
		
		String pageURL = C.getCurrentUrl();
		System.out.println("Page URL = " + pageURL);
		

	}

}
