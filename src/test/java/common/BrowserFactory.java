package common;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
	 

		
		public class BrowserFactory {

			public WebDriver driver;

			@BeforeSuite

			public void setup() {

				String browser1="chrome";

				if (browser1.equalsIgnoreCase("chrome")) {

					System.setProperty("webdriver.chrome.driver", "C:\\Users\\harikrishnan.b\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

					driver = new ChromeDriver();


				}

				else if (browser1.equalsIgnoreCase("edge")) {

					System.setProperty("webdriver.edge.driver", "C:\\Users\\harikrishnan.b\\Downloads\\edgedriver_win64\\msedgedriver.exe");

					driver = new EdgeDriver();

				}

				else {

					System.out.println("Invalid Browser");

					driver.close();

				}

				driver.get("https://www.saucedemo.com/");

			}

			}

		 

	}
	 


