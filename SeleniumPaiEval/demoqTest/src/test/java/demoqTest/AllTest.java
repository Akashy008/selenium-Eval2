package demoqTest;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AllTest extends Base {
	@Test
	public void testTextbox() {
		driver.get("https://demoqa.com/text-box");
		driver.findElement(By.id("userName")).sendKeys("Akash");
		driver.findElement(By.id("userEmail")).sendKeys("Akash@gmail.com");
		driver.findElement(By.id("currentAddress")).sendKeys("MAsai, bangalore");
		driver.findElement(By.id("permanentAddress")).sendKeys("dehradun, uk");
		driver.findElement(By.id("submit")).click();
		String output = driver.findElement(By.id("output")).getText();
		Assert.assertTrue(output.contains("Akash"));)
	}
	@Test
	
	public void testCheckBox() {
		driver.get("https://demoqa.com/checkbox");
		driver.findElement(By.className("rct-collapse rct-collapse-btn")).click();
		driver.findElement(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[3]/span/label/span[3]")).click();
		
		String result = driver.findElement(By.xpath("//*[@id=\"result\"]/span[2]")).getText();
		Assert.assertEquals (result, "downloads");
	}
	@Test
	public void testAlert() {
		driver.get("https://demoqa.com/alerts");
		driver.findElement(By.id("confirmButton")).click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		String msg = driver.findElement(By.id("confirmResult")).getText();
		Assert.assertTrue(msg.contains("Ok"));
	}
	@Test
	public void testIframe() {
		driver.get("https://demoqa.com/frames");
		driver.switchTo().frame("frame1");
		
		String text = driver.findElement(By.id("sampleHeading")).getText();
		Assert.assertEquals(text, "This is a sample page");
		driver.switchTo().defaultContent();
	}
//	@Test
//	public void testBrowserWindow() {
//		driver.get("https://demoqa.com/browser-windows");
//		driver.findElement(By.id("windowButton")).click();
//		
//		String windows = driver.getWindowHandle();
//		String handle = driver.getWindowHandle();
//	
//		driver.switchTo().window(windows);
//		
//		String mssg = driver.findElement(By.id("sampleHeading")).getText();
//		Assert.assertEquals(mssg, "This is a sample page");
//		driver.close();
//		driver.switchTo().window(windows);
//		
//	}
	@DataProvider 
	
	public Object[][]getData(){
		return new Object[][] {
			{"Akash", "yadav", "akash@gmail.com", "Male", "1111111111"},
			{"bhumi","yadav","bhumi@gmail.com","Male", "1111111111"}
		};
	}
	
	@Test(dataProvider = "getData")
	public void testSubmit(String firstname, String lastname,String email, String gender, String mobile) {
		driver.get("https://demoqa.com/automation-practice-form");
		driver.findElement(By.id("firstName")).sendKeys("firstname");
		driver.findElement(By.id("lastName")).sendKeys("lastname");
		driver.findElement(By.id("userEmail")).sendKeys("email");
		driver.findElement(By.xpath("//*[@id=\"genterWrapper\"]/div[2]/div[1]/label" + gender + "")).click();
		driver.findElement(By.id("userNumber")).sendKeys("mobile");
		
	}
		
}
