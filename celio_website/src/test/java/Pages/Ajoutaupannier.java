package Pages;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Helper.Config;

public class Ajoutaupannier {
@FindBy(xpath="//div[contains(@class,'swatch-option') and @option-type='3']")
List<WebElement>couleurs;
@FindBy(xpath="//div[contains(@class,'swatch-option') and @option-type='0']")
List<WebElement>tailles;
@FindBy(id="product-addtocart-button")
WebElement addToCartBtn;
@FindBy(xpath="/html/body/div[2]/div/div[1]/div[2]/div/div[2]/div/div[2]/div/div/button")
WebElement check ;
@FindBy(xpath="/html/body/main/div/section/div[2]/div/div[3]/form/div[1]/table/tbody/tr[1]/td[1]/div/strong/a")
WebElement text ;

@FindBy(xpath="//dl[@class='item-options']/dd[preceding-sibling::dt[1][normalize-space()='Couleur']]")
WebElement couleurPanier;

@FindBy(xpath="//dl[@class='item-options']/dd[preceding-sibling::dt[1][normalize-space()='Taille']]")
WebElement taillePanier;
public Ajoutaupannier() {
    PageFactory.initElements(Config.driver, this);
}

public void addingtocart(String tcouleur ,String ttaille) {
	 WebDriverWait wait = new WebDriverWait(
	            Config.driver, Duration.ofSeconds(10));

	    // 1) Pick color only if it is not already selected
	    boolean colorFound = false;

	    for (WebElement c : couleurs) {

	        String label = c.getAttribute("option-label");

	        if (label != null && label.equalsIgnoreCase(tcouleur)) {

	            colorFound = true;

	            String ariaChecked = c.getAttribute("aria-checked");
	            String classes = c.getAttribute("class");

	            boolean isSelected =
	                    "true".equalsIgnoreCase(ariaChecked)
	                    || (classes != null && classes.contains("selected"));

	            if (!isSelected) {
	                wait.until(ExpectedConditions.elementToBeClickable(c));
	                c.click();
	                System.out.println("Color selected: " + tcouleur);
	            } else {
	                System.out.println("Color already selected: " + tcouleur);
	            }

	            break;
	        }
	    }

	    if (!colorFound) {
	        throw new RuntimeException("Couleur introuvable: " + tcouleur);
	    }

	    // 2) Pick size only if it is not already selected
	    boolean sizeFound = false;

	    for (WebElement t : tailles) {

	        String label = t.getAttribute("option-label");

	        if (label != null && label.equalsIgnoreCase(ttaille)) {

	            sizeFound = true;

	            String ariaChecked = t.getAttribute("aria-checked");
	            String classes = t.getAttribute("class");

	            boolean isSelected =
	                    "true".equalsIgnoreCase(ariaChecked)
	                    || (classes != null && classes.contains("selected"));

	            if (!isSelected) {
	                wait.until(ExpectedConditions.elementToBeClickable(t));
	                t.click();
	                System.out.println("Size selected: " + ttaille);
	            } else {
	                System.out.println("Size already selected: " + ttaille);
	            }

	            break;
	        }
	    }

	    if (!sizeFound) {
	        throw new RuntimeException(
	                "Taille introuvable (ou non disponible): " + ttaille);
	    }

	    // 3) Add to cart
	    wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
	    addToCartBtn.click();

	    // 4) Wait for confirmation and open cart
	    wait.until(ExpectedConditions.elementToBeClickable(check));
	    check.click();

	}

public void checking(String expectedColor ,String expectedSize ) {

	WebDriverWait wait = new WebDriverWait(
            Config.driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.visibilityOf(couleurPanier));
    wait.until(ExpectedConditions.visibilityOf(taillePanier));

    Assert.assertEquals(
            expectedColor,
            couleurPanier.getText().trim()
    );

    Assert.assertEquals(
            expectedSize,
            taillePanier.getText().trim()
    );
}




}



