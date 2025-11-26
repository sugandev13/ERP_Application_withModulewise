package product_Master;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class productMaster_1 {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Master;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		Master = new ChromeDriver();
		
		Master.get("https://erp1.cal4care.com:4002/#/login");
		Master.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement logInTab = Master.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);
		
		WebElement userName = Master.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");
		
		WebElement passWord = Master.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");
		
		WebElement sendOtp = Master.findElement(By.id("send_otp_id"));
		sendOtp.click();
		Master.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		WebElement oTp = Master.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		Master.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement addButtonName = Master.findElement(By.xpath("//*[@title='Add New Quotation']"));
		
		String name = addButtonName.getAttribute("title");
		System.out.println("Add Button Tooltip Name = "+name);
		Thread.sleep(1000);
		
		WebElement stockMaster = Master.findElement(By.xpath("//*[@href='#/stock1']"));
		
		Actions a = new Actions(Master);
		a.moveToElement(stockMaster).build().perform();
		
		WebElement proMaster = Master.findElement(By.xpath("//*[@href='#/ProductMaster1']"));
		proMaster.click();
		Thread.sleep(2000);
		
		String pageTitle = Master.getTitle();
		System.out.println("Page Name = "+pageTitle);
		
		WebElement addMaster = Master.findElement(By.xpath("//*[@title='Add Product Master']"));
		addMaster.click();
		
		Select dd = new Select(Master.findElement(By.xpath("//*[@name='add_ProductMasterCatName']")));
		dd.selectByIndex(1);
		
		WebElement productNameField = Master.findElement(By.xpath("//*[@formcontrolname='add_ProductMasterName']"));
		productNameField.sendKeys("Test Automation");
		
		WebElement add_ProductMasterDesc = Master.findElement(By.xpath("//*[@formcontrolname='add_ProductMasterDesc']"));
		add_ProductMasterDesc.sendKeys("Test Description Automation");
		
		WebElement attachMent = Master.findElement(By.xpath("//*[@formcontrolname='add_ProductMasterAttachment']"));
		attachMent.sendKeys("C:\\Users\\kk\\Downloads\\members-data_2025-10-24.csv");
		
		WebElement saveButton = Master.findElement(By.xpath("(//*[contains(text(),'Add')])[42]"));
		saveButton.click();
		
	}

}
