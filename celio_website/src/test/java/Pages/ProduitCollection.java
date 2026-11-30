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

public class ProduitCollection {

    @FindBy(xpath = "//h5[contains(@class,'product-item-name')]//a")
    private List<WebElement> produits;

    @FindBy(xpath = "//h1")
    private WebElement produitTitre;

    public ProduitCollection() {
        PageFactory.initElements(Config.driver, this);
    }

    public void findproduct(String nomProduit) {
        WebDriverWait wait = new WebDriverWait(Config.driver, Duration.ofSeconds(20));

        for (WebElement produit : wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                org.openqa.selenium.By.xpath("//h5[contains(@class,'product-item-name')]//a")))) {
            if (produit.getText().contains(nomProduit)) {
                wait.until(ExpectedConditions.elementToBeClickable(produit)).click();
                return;
            }
        }

        Assert.fail("Produit introuvable dans la collection: " + nomProduit);
    }

    public void verification(String titre) {
        WebDriverWait wait = new WebDriverWait(Config.driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(produitTitre));
        Assert.assertTrue(produitTitre.getText().contains(titre));
    }
}