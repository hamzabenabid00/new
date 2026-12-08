package StepDef;

import org.openqa.selenium.firefox.FirefoxDriver;

import Helper.Config;
import Helper.Utlis;
import Pages.Ajoutaupannier;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AjoutpannierStepDef {
	@Given("utlisateur est dans la page  de produit")
	public void utlisateur_est_dans_la_page_de_produit() throws Exception {
		Config.driver = new FirefoxDriver();
		Config.maxwin();
		Config.driver.get(Utlis.getProperty("productlink"));
	}
	@When("lutilisateur est cliquer sur le couleur  {string} et cliquer sur la taille {string}")
	public void lutilisateur_est_cliquer_sur_le_couleur_et_cliquer_sur_la_taille(String a, String b) {
		 Ajoutaupannier pannier = new Ajoutaupannier();
		 pannier.addingtocart(a, b);
		
	}
	@Then("utlisateur est dirige vers la pannier  et verifier couleur {string} et taille {string}")
	public void utlisateur_est_dirige_vers_la_pannier_et_verifier_couleur_et_taille(String string, String string2) {
		Ajoutaupannier pannier = new Ajoutaupannier();
		pannier.checking(string, string2);
		Config.driver.quit();
	}
	
}
