import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CodePenAutomation {

	public static void main(String[] args) {

		String cssCode = """
				div {
				 background-color: blue;
				 border-radius: 100%;
				 height: 50px;
				 left: calc(50% - 50px);
				 position: absolute;
				 right: calc(50% - 50px);
				 width: 50px;
				 animation: bounce 1s ease-in-out infinite;
				 animation-fill-mode: both;
				 animation-direction: alternate;
				}
				span {
				 border-radius: 100%;
				 bottom: 32.5%;
				 left: calc(50% - 50px);
				 right: calc(50% - 50px);
				 position: absolute;
				 content: '';
				 background-color: black;
				 filter: blur(3px);
				 width: 50px;
				 height: 5px;
				 animation: shadow 1s ease-in-out infinite;
				 animation-fill-mode: both;
				 animation-direction: alternate;
				 z-index: -1;
				}
				@keyframes bounce {
				 from {
				 top: 25%;
				 transform: scaleX(79.5%) scaleY(65%);
				 }
				 to {
				 top: 55%;
				 transform: scale(100%);
				 }
				}
				@keyframes shadow {
				 from {
				 opacity: 0;
				 transform: scale(0);
				 }
				 to {
				 opacity: .5;
				 transform: scale(100%);
				 }
				}
				""";

		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		ChromeDriver driver = new ChromeDriver(chromeOptions);
		driver.get("https://codepen.io/rolandixor/pen/mdwZReq");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		By codeMirrorLocator = By.cssSelector("div.CodeMirror");

		List<WebElement> codeMirrorList = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(codeMirrorLocator));
		WebElement cssCodeMirror = codeMirrorList.get(1);

		By cssTextAreaLocator = By.tagName("textarea");

		WebElement cssTextAreaElement = cssCodeMirror.findElement(cssTextAreaLocator);// chaining of web element
		// cssTextAreaElement.sendKeys("hello I am Chaitali"); //ElementNotInteractable
		// exception

		Actions actions = new Actions(driver);
		actions.click(cssTextAreaElement).perform();

		cssTextAreaElement.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		cssTextAreaElement.sendKeys(Keys.DELETE);

		cssTextAreaElement.sendKeys(cssCode);

	}

}
