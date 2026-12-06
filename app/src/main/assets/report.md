eres's the pdf
# Rapport de TP - R309 Programmation Événementielle
**Étudiante :** Amani Ben Amor  
**Classe :** B2  
**Module :** R309 - Programmation Événementielle (IUT / BUT Informatique)  

---

## 1. Introduction et Présentation Fonctionnelle

Ce projet Android a été développé dans le cadre du module **R309 Programmation Événementielle**. L'objectif principal est de maîtriser les concepts clés de la programmation événementielle sur Android (gestion des écouteurs/listeners, gestionnaires d'événements, expressions lambda, intents, timers, cycle de vie des activités et gestion des threads).

L'application intègre l'ensemble des éléments demandés dans le sujet de TP (`R309_TP.pdf`) :
1. **Hello World & Accueil (`MainActivity`) :** Affichage d'un message personnalisé avec les informations de l'étudiante (**Amani Ben Amor - Classe B2**), attribution programmatique via `findViewById`, journalisation du cycle de vie (`onResume`, `onPause`, `onStop`), et navigation vers les différents modules.
2. **Formulaire (`FormActivity` & `FormResultActivity`) :** Formulaire de saisie avec des champs de texte, deux boutons radio permettant de changer dynamiquement la couleur d'arrière-plan du bouton "Envoyer", un bouton "Reset" pour réinitialiser les champs, une validation avec popup (`AlertDialog`) en cas de champs vides, et une transmission de données sécurisée entre activités via un `Intent`.
3. **SwapGame (`SwapGameActivity`) :** Jeu interactif basé sur le choix 1 du sujet.
   - Popup initiale de 3 secondes indiquant la cible aléatoire (gauche ou droite).
   - Compte à rebours de 10 secondes (disparaissant après 5 secondes).
   - Mécanisme de swap entre deux pseudo-pages.
   - Gestion de l'inactivité : écran noir (freeze) de 2 secondes d'inactivité avec réinitialisation/auto-swap.
   - Évaluation du score à la fin du temps imparti.
4. **WizardColor (`WizardColorActivity` & `ColorActivity`) :** Application interactive basée sur le choix 2 du sujet.
   - 3 curseurs (`SeekBar`) pour le Rouge, le Vert et le Bleu (0 à 255) avec mise à jour en temps réel de l'aperçu de la couleur via des écouteurs d'événements.
   - Bouton de colorisation.
   - Navigation vers `ColorActivity` avec transmission des niveaux RGB.
   - Minuteur d'inactivité de 30 secondes : basculement de l'écran en noir avec apparition du bouton "Light On" permettant de revenir en arrière.
5. **Démonstration du Blocage du Thread UI (`BlockingDemoActivity`) :** Illustration technique et comparative entre une mauvaise pratique (blocage du thread principal avec `Thread.sleep` provoquant une gelée de l'application / ANR) et une bonne pratique (utilisation d'un `Handler` pour différer une tâche en arrière-plan sans bloquer l'interface).

---

## 2. Concepts de Programmation Événementielle Utilisés

### A. Listeners et Event Handlers
La programmation événementielle repose sur le modèle *Observer* / *Listener*. Lorsqu'un utilisateur interagit avec l'interface (clic sur un bouton, déplacement d'un curseur `SeekBar`, sélection d'un bouton radio), l'événement est intercepté par un écouteur enregistré sur le composant.
- **Exemple (Bouton et Lambda) :**
  ```java
  btnSend.setOnClickListener(v -> {
      // Événement déclenché lors du clic sur le bouton Envoyer
  });
  ```

### B. Expressions Lambda
Les expressions lambda (introduites en Java 8) permettent d'alléger l'écriture des classes anonymes pour les interfaces fonctionnelles (comme `View.OnClickListener` ou `RadioGroup.OnCheckedChangeListener`).
- **Exemple :**
  ```java
  rgColor.setOnCheckedChangeListener((group, checkedId) -> {
      if (checkedId == R.id.rbRed) {
          btnSend.setBackgroundColor(Color.RED);
      }
  });
  ```

### C. Gestion des Timers et Handlers
Pour exécuter des tâches différées ou périodiques (comptes à rebours du jeu, minuteurs d'inactivité), la classe `android.os.Handler` associée à `Looper.getMainLooper()` est utilisée pour planifier des blocs de code (`Runnable`) sur le fil d'exécution principal ou en différé.
- **Exemple (Timer de SwapGame) :**
  ```java
  handler.postDelayed(timerRunnable, 1000);
  ```

### D. Utilisation des Intents
Les `Intent` permettent d'assurer la communication entre les différents composants d'une application Android (en particulier entre `Activity`). Ils transportent des données sous forme de paires clé-valeur (`putExtra`).
- **Exemple :**
  ```java
  Intent intent = new Intent(FormActivity.this, FormResultActivity.class);
  intent.putExtra("EXTRA_NAME", name);
  startActivity(intent);
  ```

---

## 3. Analyse des Bonnes et Mauvaises Pratiques (Thread UI)

### Le Piège du Blocage du Thread UI (ANR)
Sur Android, l'intégralité du rendu graphique et des interactions utilisateur est gérée par un unique fil d'exécution : le **Thread UI** (ou Main Thread). Si une opération longue (calcul lourd, accès réseau synchrone, `Thread.sleep`) y est exécutée, l'application ne plus traiter les événements tactiles, ce qui conduit à une erreur **ANR (Application Not Responding)** et à un gel total de l'interface.

- **Cas de la mauvaise pratique implémentée dans le TP :**
  ```java
  Thread.sleep(5000); // Bloque le Main Thread pendant 5 secondes
  ```
- **Bonne pratique :** Utiliser des mécanismes asynchrones, des `Handler` avec `postDelayed`, ou des Coroutines Kotlin pour déléguer les traitements lourds ou différés hors du thread principal.

---

## 4. Conclusion

Ce travail pratique m'a permis de consolider mes compétences en développement Android et en programmation événementielle. La réalisation des modules (Formulaire, SwapGame, WizardColor) a illustré concrètement la puissance des écouteurs, des intents et de la gestion temporelle.

- **Portion de code la plus fière :** Le mécanisme de gestion de l'inactivité et du freeze dans `SwapGameActivity` et `ColorActivity`, combinant `Handler`, `Runnable` et modification dynamique de l'UI.
- **Problèmes techniques surmontés :** La synchronisation des threads avec le `Handler` pour éviter les fuites mémoire lors de la destruction des activités (`onDestroy`).
- **Usage des LLM :** L'assistant IA a été utilisé comme tuteur d'architecture pour structurer les différentes activités selon les meilleures pratiques Android et pour rédiger ce rapport de synthèse.
