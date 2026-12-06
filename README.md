# Amani App - R309 Programmation Événementielle

**Étudiante :** Amani Ben Amor  
**Classe :** B2  
**Module :** R309 - Programmation Événementielle (IUT / BUT Informatique)  

---

## 📥 Téléchargement (APK)
Vous pouvez télécharger directement l'application compilée pour la tester sur votre appareil :
👉 **[Télécharger l'APK (release/amani-release.apk)](release/amani-release.apk)**

---

## Aperçu de l'Application & Scénarios Testés

### 1. Menu Principal & Hello World
Affichage du message d'accueil avec les informations de l'étudiante assigné dynamiquement via `findViewById`.  
![Main Screen](screenshots/screenshot_1_main.png)

### 2. Formulaire (TP1) & Validation des Champs Vides
Saisie de formulaire, sélection de la couleur du bouton Envoyer via boutons radio, et popup d'erreur en cas de champs vides.  
<p float="left">
  <img src="screenshots/screenshot_2_form_empty.png" width="45%" />
  <img src="screenshots/screenshot_2_form_dialog.png" width="45%" />
</p>

### 3. Formulaire Rempli & Transmission par Intent
Formulaire rempli et transmission réussie des données vers la seconde activité (`FormResultActivity`).  
<p float="left">
  <img src="screenshots/screenshot_3_form_filled.png" width="45%" />
  <img src="screenshots/screenshot_4_form_result.png" width="45%" />
</p>

### 4. SwapGame (Projet 1)
Jeu interactif avec compte à rebours, objectifs de pages et gestion du freeze par écran noir en cas d'inactivité.  
<p float="left">
  <img src="screenshots/screenshot_5_swapgame_start.png" width="45%" />
  <img src="screenshots/screenshot_6_swapgame_play.png" width="45%" />
</p>

### 5. WizardColor (Projet 2) & ColorActivity
Sélecteurs RGB (SeekBars) avec mise à jour en temps réel et reconnaissance précise du nom de la couleur.  
<p float="left">
  <img src="screenshots/screenshot_7_wizardcolor.png" width="45%" />
  <img src="screenshots/screenshot_8_coloractivity.png" width="45%" />
</p>

### 6. Démonstration du Blocage du Thread UI
Comparaison entre le gel de l'application (Thread.sleep) et l'exécution asynchrone fluide (Handler).  
<p float="left">
  <img src="screenshots/screenshot_9_blocking_demo.png" width="45%" />
  <img src="screenshots/screenshot_9_blocking_done.png" width="45%" />
</p>

---

## Rapport Complet
Le rapport détaillé du projet se trouve dans le fichier [`app/report.md`](app/report.md).
