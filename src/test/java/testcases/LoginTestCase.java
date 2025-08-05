package testcases;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import common.BrowserFactory;
import element.LoginElement;
import testcases.checkout; // Assuming this is where getLoginData is defined


public class LoginTestCase {

    WebDriver driver;
    LoginElement loginPage;

    @BeforeClass
    public void init() {
        BrowserFactory browserFactory = new BrowserFactory();
        browserFactory.setup();
        driver = browserFactory.driver;

        loginPage = PageFactory.initElements(driver, LoginElement.class);
    }

    @Test
    public void loginUsingExcelData() throws Exception {
        String filePath = "C:\\Users\\dhanush.striv\\Downloads\\login_test_data.xlsx";

        List<String[]> credentials = checkout.getLoginData(filePath); // Correct method call

        for (String[] cred : credentials) {
            String username = cred[0];
            String password = cred[1];

            System.out.println("Username: " + username);
            System.out.println("Password: " + password);

            loginPage.setUsername(username);
            loginPage.setPassword(password);
            loginPage.setLoginButton();

            // Optional: Add validation or logout
            driver.navigate().refresh(); // Reset for next login
        }
    }
}
