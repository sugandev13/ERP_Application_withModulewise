package ledger_Module;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Purchase_Entry {

	public static void main(String[] args) throws InterruptedException, AWTException {
		// TODO Auto-generated method stub
		
		WebDriver P;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		P = new ChromeDriver();
		
		P.get("https://erp1.cal4care.com:4002/#/login");
		P.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement logInTab = P.findElement(By.id("Login-tab"));
		logInTab.click();
		Thread.sleep(2000);
		
		WebElement userName = P.findElement(By.xpath("//*[@placeholder='Username']"));
		userName.sendKeys("dev");
		
		WebElement passWord = P.findElement(By.xpath("//*[@placeholder='Password']"));
		passWord.sendKeys("welcome");
		
		WebElement sendOtp = P.findElement(By.id("send_otp_id"));
		sendOtp.click();
		P.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		WebElement oTp = P.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		oTp.sendKeys("654987");
		oTp.sendKeys(Keys.RETURN);
		P.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement ledger = P.findElement(By.xpath("(//*[@href='#/transactionnew'])[1]"));
		
		Actions a = new Actions(P);
		a.moveToElement(ledger).build().perform();
		
		WebElement PE = P.findElement(By.xpath("//*[@href='#/ledgerPurchaseEntry']"));
		PE.click();
		Thread.sleep(2000);
		
		WebElement add = P.findElement(By.xpath("//*[@title='Add New Purchase Order']"));
		
		@SuppressWarnings("deprecation")
		String addButton = add.getAttribute("title");
		System.out.println("Button Tooltip is "+ addButton);
		
		add.click();
		
		WebElement vendorName = P.findElement(By.xpath("(//*[@type='text'][@aria-autocomplete='list'])[10]"));
		vendorName.sendKeys("Test Vendor");
		Thread.sleep(5000);
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		Select type = new Select(P.findElement(By.id("add_PurchaseType")));
		type.selectByIndex(4);
		
		P.findElement(By.xpath("//*[@formcontrolname='add_InvoiceNo']")).sendKeys("123456789");
		
		P.findElement(By.xpath("//*[@formcontrolname='add_purchaseContent']")).sendKeys("Testing With Automation");
		
		P.findElement(By.xpath("//*[@formcontrolname='add_PONo']")).sendKeys("1234500");
		
		P.findElement(By.xpath("//*[@formcontrolname='add_taxAmount']")).sendKeys("12");
		
		P.findElement(By.xpath("//*[@formcontrolname='add_amount']")).sendKeys("2808");
		
		P.findElement(By.xpath("(//*[contains(text(),'Save')])[20]")).click();
		Thread.sleep(2000);

	}

}
