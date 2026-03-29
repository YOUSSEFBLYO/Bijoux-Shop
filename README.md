BijouxShop est une application web de vente de bijoux en ligne développée avec Spring Boot (backend) et une interface moderne.
Elle permet de gérer :

Les bijoux — catalogue avec nom, catégorie, matière, prix et stock
Les clients — inscription, profil et historique d'achats
Les ventes — création de commandes avec lignes de vente, calcul du montant total et suivi du statut (EN_COURS → VALIDEE → EXPEDIEE → LIVREE)

Le système repose sur une base de données relationnelle avec des entités JPA (Bijou, Client, Vente, LigneVente) liées entre elles, et expose une API REST pour interagir avec le frontend.
