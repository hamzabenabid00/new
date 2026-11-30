package Pages;

import static org.junit.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Helper.Config;

public class Ajoutpanier {
	@FindBy(xpath="//div[contains(@class,'swatch-option') and @option-label]")
	List<WebElement> couleurs;
	@FindBy(xpath="//div[@role='option' and @option-label] | //div[contains(@class,'swatch-option') and @option-label]")
	List<WebElement> tailles;
	@FindBy(id="product-addtocart-button")
	WebElement addbtn;

	public Ajoutpanier() {
		PageFactory.initElements(Config.driver, this);
	}

	public void ajoutproduct(String ccouleur, String ttailles) {
		WebDriverWait wait = new WebDriverWait(Config.driver, Duration.ofSeconds(20));
		boolean couleurTrouvee = false;
		boolean tailleTrouvee = false;

		for (WebElement couleur : couleurs) {
			String colorName = couleur.getAttribute("option-label");
			if (colorName != null && colorName.equalsIgnoreCase(ccouleur)) {
				wait.until(ExpectedConditions.elementToBeClickable(couleur)).click();
				couleurTrouvee = true;
				break;
			}
		}

		for (WebElement taille : tailles) {
			String sizeName = taille.getAttribute("option-label");
			if (sizeName != null && sizeName.equalsIgnoreCase(ttailles)) {
				String selected = taille.getAttribute("aria-checked");
				if (!"true".equals(selected) && !taille.getAttribute("class").contains("selected")) {
					wait.until(ExpectedConditions.elementToBeClickable(taille)).click();
				}
				tailleTrouvee = true;
				break;
			}
		}

		assertTrue("Couleur introuvable: " + ccouleur, couleurTrouvee);
		assertTrue("Taille introuvable: " + ttailles, tailleTrouvee);
		wait.until(ExpectedConditions.elementToBeClickable(addbtn)).click();
	}

	public void verification(String text) {
		WebDriverWait wait = new WebDriverWait(Config.driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.or(
			ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'message-success')]")),
			ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'counter-number') and not(normalize-space()='0')]"))
		));
		Config.driver.get("https://celio.tn/checkout/cart/");

		wait.until(ExpectedConditions.urlContains("checkout/cart"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body")));
		assertTrue(Config.driver.getPageSource().toLowerCase().contains(text.toLowerCase()));
	}
}