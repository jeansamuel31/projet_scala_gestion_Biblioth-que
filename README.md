# Gestion de Bibliothèque — Scala

Projet académique Scala implémentant un système de gestion de bibliothèque en ligne de commande : ajout de livres et d'utilisateurs, gestion des emprunts et des retours.

---

## Fonctionnalités

- **Inscription d'un utilisateur** dans le système
- **Ajout d'un livre** (titre, auteur, genre)
- **Emprunt d'un livre** avec dates de début et de retour
- **Retour d'un livre** par un utilisateur
- **Retrait d'un livre** de la bibliothèque
- **Affichage des livres empruntés** (avec emprunteur et dates)
- **Affichage du catalogue complet** de la bibliothèque
- **Affichage des livres disponibles** à l'emprunt
- **Validation des données** : vérification que le livre et l'utilisateur existent avant tout emprunt, et qu'un livre non disponible ne peut pas être emprunté deux fois

---

## Structure du projet

```
projet_scala_bibliotheque/
└── projet_scala_bibliotheque.scala   # Fichier source unique
```

### Classes principales

| Classe | Rôle |
|--------|------|
| `Livre` | Représente un livre (id, titre, auteur, genre) |
| `Utilisateur` | Représente un membre inscrit (id, nom) |
| `Emprunt` | Représente un emprunt actif (livre, utilisateur, date début, date fin) |
| `Bibliotheque` | Contient les listes et toutes les méthodes de gestion |

---

## Lancement

### Prérequis

- Scala 3 (ou Scala 2.13+ avec adaptation du `@main`)
- JDK 8 ou supérieur

### Compilation et exécution

```bash
# Compilation
scalac projet_scala_bibliotheque.scala -d bin/

# Exécution
scala -cp bin/ run
```

Ou directement avec `scala` (mode script) :

```bash
scala projet_scala_bibliotheque.scala
```

---

## Déroulement

Au lancement, le programme affiche un menu interactif :

```
taper 1 pour inscrire un client
taper 2 pour ajouter un livre
taper 3 pour emprunter un livre à la bibliothèque
taper 4 pour retirer un livre de la bibliothèque
taper 5 pour afficher la liste des livres empruntés
taper 6 pour afficher la liste des livres de la bibliothèque
taper 7 pour afficher la liste des livres disponibles à l'emprunt
taper 8 si l'utilisateur veut retourner un livre
taper 0 pour quitter le programme
```

Les dates d'emprunt sont saisies année / mois / jour et validées via `java.time.LocalDate`.

---

## Exemple d'utilisation

```
> 2 → Ajouter "Le Petit Prince" / Antoine de Saint-Exupéry / Roman
> 1 → Inscrire l'utilisateur "Alice"
> 3 → Alice emprunte "Le Petit Prince" du 2026-12-01 au 2026-12-15
> 7 → "Le Petit Prince" n'apparaît plus dans les livres disponibles
> 8 → Alice retourne "Le Petit Prince"
> 7 → "Le Petit Prince" est à nouveau disponible
```

---

## Concepts Scala illustrés

- **Classes et instances** (`class`, `new`)
- **Listes immuables** (`List`, `:+`, `filterNot`, `find`, `exists`)
- **Pattern matching** (`match / case`)
- **Types `Option`** (`Some`, `None`) pour la gestion des cas d'erreur sans exception
- **`java.time.LocalDate`** pour la gestion des dates
- **Entrées console** (`readLine`, `readInt`)

---

## Auteur

Jean-Samuel HAUDIE — Projet Scala, EFREI Paris
