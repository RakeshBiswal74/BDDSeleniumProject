package testScripts;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.edge.EdgeOptions;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.firefox.FirefoxOptions;

	import io.github.bonigarcia.wdm.WebDriverManager;

	public class OpenURL {
	    private WebDriver driver;
	    private String url;

	    public OpenURL(WebDriver driver, String url) {
	        this.driver = driver;
	        this.url = url;
	    }

	    public void openUrl() {
	        driver.get(url);
	    }

	    public void printTitle() {
	        System.out.println("Page Title: " + driver.getTitle());
	    }

	    public void login_Application() {
	        try {
	            this.openUrl();
	            this.printTitle();
	        } catch (Exception e) {
	            System.err.println("Error occurred: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }
	}