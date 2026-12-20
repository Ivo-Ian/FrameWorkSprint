# FrameWorkSprint

Mini-framework Java type front controller, developpe par sprints cumulatifs.

Implementation originale inspiree du sujet de [sarubidy/mini-framework](https://github.com/sarubidy/mini-framework)
(voir ATTRIBUTION.md) : le code a ete ecrit separement, sans reprendre le source d'origine.

## Contenu des branches

| Branche | Contenu |
|---|---|
| sprint0 | Servlet frontal unique (doGet/doPost) |
| sprint1 | Annotation @Controlleur + scan des classes du projet |
| sprint2 | Annotation @Route et table de routage par URL |
| sprint3 | Verbes HTTP (GET/POST) et invocation par reflexion |
| Sprint6 | Listener d'init, ModelAndView, reponses JSON (@ApiRest) |
| spring | Injection du WebApplicationContext de Spring |
| sprint7 | Binding des parametres simples de requete |
| sprint7#bis | Binding d'objets depuis les formulaires (prefixe.champ) |
| sprint7améliore | Binding recursif et listes d'objets indexes (pers[0].nom) |
| sprint-8 | Upload de fichiers (parametre Part) |
| sprint-9 | Sessions injectees (MaSession, @SessionVar) |
| sprint-10 | Authentification (@ConnexionRequise) et roles (@RoleRequise) |
| Sprint-11 | Controlleurs en singleton (MagasinControlleurs) |

## Tester

Deployer le projet dans Tomcat, puis :

- /salut : texte simple
- /page et /accueil?nom=Rakoto : vues JSP
- /formulaire puis /personne : binding d'objet
- /upload puis /envoi : upload de fichier
- /connexion?pseudo=Rakoto puis /profil : session
- /login, /espace, /admin : authentification et roles
