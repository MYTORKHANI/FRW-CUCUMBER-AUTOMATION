

Feature: Je verifie la page register 
En tant que utilisateur je veux m inscrire au site mercury

  @register
  Scenario:Je verifie la page d inscription
   Given Je me connecte sur l application mercury register
   When Je saisis le firstname "medyoussef"
   And  Je saisis le lastname "torkhani"
   And  Je saisis le phone "25332337"
   And  Je saisis l email "medyousseftorkhani@gmail.com"
   And  Je saisis l adresse "18 rue tunis"
   And  Je saisis le city "Ariana"
   And  Je saisis le state "Ariana"
   And  Je saisis le postal code "2080"
   And  Je saisis le country "Tunisia"
   And  Je saisis le username "josephtor"
   And  Je saisis le password "testauto2026"
   And  Je saisis le confirm password "testauto2026"
   And  Je clique sur le bouton envoyer
   Then Je me redirige vers la page registerprofile "Thank you for registering. You may now sign-in using the user name and password you've just entered."

    
    