package SeleniumJavaTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LoginTest {

        void loginTest() {
        	
       // Java Project 	
       // Open the firefox Browser
        	
       WebDriver driver=new FirefoxDriver();
       driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
       //---------------------Operation Code--------------------//
       //Get the title of the WebPage
       
      // driver.getTitle()  //OrangeHRM - New Level of HR Management
       String title = driver.getTitle();
       System.out.println("title of the webpage:"+title);
        
       
       //---------------------Verification Code------------------//
        
       if(title.equals("OrangeHRM - New Level of HR Management"))
          {
    	  System.out.println("title verified successfully"); 
          }
          else
          {
          System.out.println("title not verified successfully");
          }
       
       // Identify Username the Enter the Username
        driver.findElement(By.name("txtUserName")).sendKeys("Testing");
        
       // Enter The Password
        driver.findElement(By.name("txtPassword")).sendKeys("Testing");
        
       // Clicking On Login Button
        driver.findElement(By.name("Submit")).click();
       
        //--------------------------------------------------------------
        //---------------------Operation Code--------------------//
        // Identify and get the Welcome Selenium Text
        String text  = driver.findElement(By.xpath("/html/body/div[3]/ul/li[1]")).getText(); //Welcome Testing
        System.out.println(text);
        
      //---------------------Verification Code------------------//
        if(text.equals("Welcome Testing"))
        {
         System.out.println("Welcome page verified successfully");
        }
        else
        {
         System.out.println("Welcome page not verified successfully");	
        }
        
        // Clicking on Logout Button
        driver.findElement(By.xpath("/html/body/div[3]/ul/li[3]/a")).click();
        
        // Close the current Firefox Broswer
        
        driver.close();
       }
        
         public static void main (String[]args) 
        	{	
        		LoginTest login = new LoginTest();
        		
        		login.loginTest();
        	}
        }

