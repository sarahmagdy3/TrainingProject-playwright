package tests;
import org.testng.annotations.Test;

import com.microsoft.playwright.*;

import base.BaseTest;
	
public class FirstTest extends BaseTest{
	 
	   @Test
	   public void verifyTitle() {
	       page.navigate("https://www.google.com/ncr");
	       // Optional: Handle cookie popup
	       if (page.isVisible("button:has-text('Accept all')")) {
	           page.click("button:has-text('Accept all')");
	       }
	       System.out.println("Google NCR opened successfully...!");
	       System.out.println("Page Title: " + page.title());
	   }
	}

