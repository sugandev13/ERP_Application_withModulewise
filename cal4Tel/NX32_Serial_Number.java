package cal4Tel;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NX32_Serial_Number {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver N;
		System.setProperty("webdriver.chrome.driver","D:\\New\\Lenova\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		N = new ChromeDriver();
		
		N.get("https://erp1.cal4care.com:4002/#/login");
		N.manage().window().maximize();
		Thread.sleep(2000);
		
		System.out.println("Login Page Opened");
		
		WebElement loginPage = N.findElement(By.id("Login-tab"));
		loginPage.click();
		Thread.sleep(2000);
		
		WebElement userName = N.findElement(By.xpath("//*[@formcontrolname='username']"));
		userName.sendKeys("dev");
		
		WebElement passWord = N.findElement(By.xpath("//*[@formcontrolname='password']"));
		passWord.sendKeys("welcome");
		passWord.sendKeys(Keys.RETURN);
		Thread.sleep(2000);
		
		/*
		 * WebElement sendOtp = N.findElement(By.id("send_otp_id")); sendOtp.click();
		 */
			
		WebElement enterOtp = N.findElement(By.xpath("//*[@formcontrolname='verify_otp_ctrl']"));
		enterOtp.sendKeys("654987");
		enterOtp.sendKeys(Keys.RETURN);
		
		String pagetitle = N.getTitle();
		System.out.println("Page Name = "+pagetitle);
		Thread.sleep(1000);
			
		WebElement call4Tel = N.findElement(By.xpath("(//*[@href='#/cal4tel--'])[1]"));
		
		Actions a = new Actions(N);
		a.moveToElement(call4Tel).build().perform();
		Thread.sleep(2000);
		
		WebElement nx32 = N.findElement(By.xpath("//*[@href='#/nx32']"));
		nx32.click();
		Thread.sleep(1000);
		
		WebElement addSerialNo = N.findElement(By.xpath("//*[@title='Add Serial No']"));
		
		@SuppressWarnings("deprecation")
		String toolTipAdd = addSerialNo.getAttribute("title");
		System.out.println("Add Button Name =" +toolTipAdd);
		
		addSerialNo.click();
		Thread.sleep(1000);
		
		WebElement serialNumber = N.findElement(By.xpath("//*[@formcontrolname='SerialNumber']"));
		serialNumber.sendKeys("ABC123");
		
		WebElement WanAddress = N.findElement(By.xpath("//*[@formcontrolname='WANAddress']"));
		WanAddress.sendKeys("Wan123");
		
		WebElement LanAddress1 = N.findElement(By.xpath("//*[@formcontrolname='LANAddress1']"));
		LanAddress1.sendKeys("Lan123");
		
		WebElement LanAddress2 = N.findElement(By.xpath("//*[@formcontrolname='LANAddress2']"));
		LanAddress2.sendKeys("Lan@12300");
		
		WebElement order = N.findElement(By.xpath("//*[@formcontrolname='Order']"));
		order.sendKeys("Order000");
		
		WebElement modelNumber = N.findElement(By.xpath("//*[@formcontrolname='ModelNumber']"));
		modelNumber.sendKeys("ModelNumber");
		Thread.sleep(1000);
				
		WebElement saveButton = N.findElement(By.xpath("(//*[contains(text(),'Save')])[24]"));
		saveButton.click();

	}

}
