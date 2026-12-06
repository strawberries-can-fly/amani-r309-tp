# Amani App - R309 Programmation Événementielle

**Étudiante :** Amani Ben Amor  
**Classe :** B2  
**Module :** R309 - Programmation Événementielle (IUT / BUT Informatique)  

---

## Aperçu de l'Application

Cette application Android en Java rassemble l'ensemble des modules et projets demandés dans le cadre du TP R309 :
1. **Hello World & Accueil (`MainActivity`)**
2. **Formulaire de Transmission (`FormActivity`)**
3. **SwapGame (`SwapGameActivity`)**
4. **WizardColor (`WizardColorActivity`)**
5. **Démonstration du Blocage du Thread UI (`BlockingDemoActivity`)**

---

## Captures d'Écran (Screenshots)

### 1. Écran Principal (MainActivity)
Affichage du message Hello World avec les informations de l'étudiante et les boutons de navigation vers chaque module.  
![Main Screen](screenshots/main.png)

### 2. Formulaire & Intents (FormActivity)
Formulaire permettant la saisie du nom et du message, le choix de la couleur du bouton via les boutons radio, la réinitialisation, et la validation par popup d'erreur.  
![Form Screen](screenshots/form.png)

### 3. SwapGame (SwapGameActivity)
Jeu interactif avec compte à rebours, objectifs aléatoires, swipping et gestion du freeze par écran noir.  
![SwapGame Screen](screenshots/swapgame.png)

### 4. WizardColor (WizardColorActivity)
Sélecteurs RGB (SeekBars) interactifs avec mise à jour en temps réel de la couleur et minuteur d'inactivité de 30s.  
![WizardColor Screen](screenshots/wizardcolor.png)

### 5. Démonstration Thread UI (BlockingDemoActivity)
Comparaison visuelle entre le blocage du thread principal (Thread.sleep / ANR) et la bonne pratique asynchrone (Handler).  
![Blocking Demo Screen](screenshots/blocking.png)

---

## Rapport Complet
Le rapport détaillé du projet se trouve dans le fichier [`app/report.md`](app/report.md).
