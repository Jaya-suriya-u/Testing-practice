	package org.phone;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	
	import net.bytebuddy.asm.Advice.Return;
	
	public class Internalstorage {
		
		
		public static WebDriver Driver;
		
		
		public static  void browser(String url) {
			
			Driver = new ChromeDriver();
			
			Driver.get(url);
			
			Driver.manage().window().maximize();
	        
		}
		
		
		public static WebElement findID(String path) {
			
			WebElement element = Driver.findElement(By.xpath(path));
			
			return element;	
			 
		}
		
		
	
		
		
		public static void sendkey(WebElement element, String value) {
			
			element.sendKeys(value);
	
		}
		
	   public static WebElement findName(String path1) {
		// TODO Auto-generated method stub
	
		   WebElement element = Driver.findElement(By.name(path1));
	       return element;
	}
	   
	   
	   public static WebElement urlid(String path1) {
			// TODO Auto-generated method stub
	
			   WebElement element = Driver.findElement(By.id(path1));
		       return element;
		}
	   
	   
	   public static WebElement sumbit(String submipath) {
		// TODO Auto-generated method stub
		   
		   WebElement element = Driver.findElement(By.xpath(submipath));
		   element.click();
		   return element;
	
	}
	   
	   public static void waitt(long sec) {
		   
		  try {
			Thread.sleep(sec);
		}
		  
		  catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		  catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
		 
	
	}
	   
	   public static void mossee(WebElement element) {
		   Actions A = new Actions(Driver);
			  
			  A.sendKeys(Keys.ENTER).perform();
			      
	
	}
	   
	   
	   public static void morsee(WebElement element, String value) {
		  
			element.sendKeys(value);
			   
			  Actions A = new Actions(Driver);
			  
			  A.sendKeys(Keys.ENTER).perform();//action using keyboadrd
			 	    
	
		}
	   
	   
	   public static void cloose() {
		
		   Driver.close();
	
	}
	  
	
	}
