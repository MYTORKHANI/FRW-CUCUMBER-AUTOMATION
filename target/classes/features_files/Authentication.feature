

Feature: Je verifie la page d authentification 
En tant que utilisateur je veux me connecter au site mercury

  @connexion
  Scenario:Je verifie la page d authentification
   Given  Je me connecte sur l application mercury
   When  Je saisis le username "test"
   And  je saisis le password "test"
   And  je clique sur le bouton submit
   Then  je me redirige vers la page home "Login Successfully"

    
    