Feature:Verif ajout produit au pannier 
Scenario: client ajout un produit au pannier
Given  utlisateur est dans la page  de produit
When lutilisateur est cliquer sur le couleur  "LIGHT HEATHER GREY" et cliquer sur la taille "s"
Then utlisateur est dirige vers la pannier  et verifier couleur "LIGHT HEATHER GREY" et taille "S"