# Document de Refactoring — Gilded Rose Kata (Java)

Ce document détaille la démarche et les modifications apportées au kata **Gilded Rose** en Java, en appliquant la grille de relecture et les six principes du **Clean Code**.

---

## 1. Contexte et Branche Git

- **Branche créée** : `refactor/gilded-rose-java`
- **Langage cible** : Java 8 / 21 (`Java/`)
- **Objectif** : Secourir le code legacy de la méthode `updateQuality`, le couvrir de tests, le refactorer pour en améliorer la lisibilité et la maintenabilité, puis implémenter le comportement du nouveau produit **Conjured**.

---

## 2. Démarche suivie

La démarche s'est déroulée en 3 étapes strictes :

1. **Écriture des tests de caractérisation** (`GildedRoseTest.java`) :
   - Fige le comportement de toutes les règles métier actuelles (articles normaux, Aged Brie, Sulfuras, Backstage passes, bornes 0 et 50).
   - Ajout des tests pour l'article **Conjured** (dégradation 2× plus rapide).
2. **Vérification initiale des tests** :
   - 14 tests sur les règles existantes **passent** (comportement d'origine préservé).
   - 2 tests sur la fonctionnalité **Conjured** **échouent** (attendu, la fonctionnalité n'existait pas).
3. **Refactoring et Implémentation de Conjured** :
   - Extraction des règles d'update vers des stratégies dédiées (`Strategy Pattern`).
   - Remplacement du bloc de `if` imbriqués par une fabrique (`Factory Pattern`).
   - Implémentation propre de `ConjuredItemUpdater`.
   - Les **16 tests passent désormais avec succès** (ainsi que la fixture de test d'approbation).

---

## 3. Architecture et fichiers ajoutés / modifiés

### Fichiers modifiés
- `Java/src/main/java/com/gildedrose/GildedRose.java` : Réduit à une simple boucle qui délègue à la fabrique.
- `Java/src/test/java/com/gildedrose/GildedRoseTest.java` : Tests unitaires de caractérisation complets avec des noms explicites.
- `Java/src/test/java/com/gildedrose/TexttestFixture.java` : Nettoyage du commentaire obsolète concernant les articles Conjured.

### Nouveaux fichiers créés (`Java/src/main/java/com/gildedrose/`)
- `ItemUpdater.java` : Classe abstraite de base définissant le patron de méthode (*Template Method*).
- `NormalItemUpdater.java` : Stratégie pour les articles normaux.
- `AgedBrieUpdater.java` : Stratégie pour l'Aged Brie.
- `SulfurasUpdater.java` : Stratégie pour l'objet légendaire Sulfuras.
- `BackstagePassUpdater.java` : Stratégie pour les pass de concert.
- `ConjuredItemUpdater.java` : Stratégie pour les objets invoqués (Conjured).
- `ItemUpdaterFactory.java` : Fabrique associant un `Item` à son `ItemUpdater` correspondant.

---

## 4. Justification des changements selon les 6 principes de Clean Code

### Principe 1 : Nommer
- **Avant** : Nombres magiques (`11`, `6`, `50`), chaînes écrites en dur répétées (`"Aged Brie"`, `"Sulfuras, Hand of Ragnaros"`, `"Backstage passes..."`).
- **Après** :
  - Constantes explicites (`AGED_BRIE`, `SULFURAS`, `BACKSTAGE_PASS`, `CONJURED_PREFIX`, `TEN_DAYS_THRESHOLD`, `FIVE_DAYS_THRESHOLD`, `NORMAL_QUALITY_DEGRADATION`, `CONJURED_QUALITY_DEGRADATION`).
  - Noms de méthodes qui expriment l'intention métier : `updateQuality()`, `updateSellIn()`, `updateQualityAfterExpiry()`, `increaseQuality()`, `decreaseQuality()`, `hasExpired()`.
  - Noms de tests décrivant le comportement : `normal_item_loses_one_quality_point_and_one_sell_in_day()`, `backstage_pass_quality_drops_to_zero_after_the_concert()`.

### Principe 2 : Découper en fonctions
- **Avant** : `GildedRose.updateQuality()` faisait 60 lignes de `if`/`else` imbriqués mélangés sur 4 niveaux d'abstraction.
- **Après** :
  - `GildedRose.updateQuality()` ne fait plus qu'une ligne utile dans sa boucle : `ItemUpdaterFactory.forItem(item).update()`.
  - La méthode `ItemUpdater.update()` (patron de méthode) orchestre l'update en 3 étapes claires :
    1. `updateQuality()`
    2. `updateSellIn()`
    3. `if (hasExpired()) updateQualityAfterExpiry()`
  - Chaque sous-classe implémente uniquement ce qui la concerne à son niveau d'abstraction.

### Principe 3 : Maîtriser les effets de bord
- **Avant** : La mutation des attributs `.quality` et `.sellIn` de `Item` était dispersée dans les boucles if sans bornage centralisé.
- **Après** :
  - La mutation est isolée dans des méthodes utilitaires final de la classe de base (`increaseQuality`, `decreaseQuality`, `setQuality`).
  - Le nom de la méthode `update()` sur l'updater annonce explicitement qu'elle va modifier l'état de l'article transmis.

### Principe 4 : Préférer l'immuable
- **Contrainte du sujet** : La classe `Item` ne pouvait pas être modifiée (règle du gobelin).
- **Application** :
  - Les champs de `ItemUpdater` (`private final Item item;`) et de la fabrique sont déclarés `final`.
  - Les constantes sont `static final`.
  - Aucune variable globale ou partagée mutable n'a été introduite.

### Principe 5 : Traiter les erreurs
- **Application** :
  - Les bornes de qualité (0 et 50) sont garanties de manière défensive et centralisée via `Math.max` et `Math.min` dans `setQuality()`, ce qui empêche tout état invalide (ex: qualité négative ou > 50), sauf pour Sulfuras qui redéfinit son comportement sans altérer sa qualité initiale de 80.

### Principe 6 : Éviter la duplication
- **Avant** : La vérification `quality < 50` et `quality > 0` était répétée une dizaine de fois dans le code d'origine.
- **Après** :
  - Le calcul des bornes (0 à 50) est écrit **une seule fois** dans `ItemUpdater.setQuality()`.
  - La décrémentation de `sellIn` est écrite **une seule fois** dans `ItemUpdater.updateSellIn()` (et surchargée comme no-op pour Sulfuras).
  - La vérification d'expiration `sellIn < 0` est écrite **une seule fois** dans `ItemUpdater.hasExpired()`.

---

## 5. Exécution des tests

### Gradle
```bash
cd Java
./gradlew test
```

### Affichage du Fixture Texte (30 jours)
```bash
cd Java
./gradlew -q text --args 30
```

### Maven (Alternative)
```bash
cd Java
./mvnw test
```

Toutes les commandes s'exécutent avec succès et valident l'ensemble des règles métier ainsi que la nouvelle règle pour les objets **Conjured**.
