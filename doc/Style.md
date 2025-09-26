# Guide de Style de Codage de l'Équipe

## Vue d'ensemble

Ce document définit les standards de codage adoptés par l'équipe pour assurer la cohérence, la lisibilité et la maintenabilité du code produit.

## Principes généraux

### Principes de base

- **Lisibilité** : Le code doit être facilement compréhensible par tous les membres de l'équipe
- **Cohérence** : Utiliser les mêmes conventions dans tout le projet
- **Simplicité** : Privilégier les solutions simples et élégantes
- **Maintenabilité** : Écrire du code facile à modifier et à étendre

### Philosophie du code

- Le code doit être auto-documenté
- Les commentaires expliquent le "**pourquoi**", pas le "**comment**"
- Respecter le principe `DRY` (Don't Repeat Yourself)
- Appliquer les principes SOLID

## Standards du langage

**Le standard de codage appliquerait les exigences spécifiques de l'UQAM pour les cours INF1020 et 2120, incluant mais non limité à :**

### Conventions de nommage

- **Variables et fonctions** : `camelCase`  
Exemples : `myVariable`, `calculateSum`
- **Constantes** : `UPPER_SNAKE_CASE`  
Exemples : `MAX_VALUE`, `DEFAULT_TIMEOUT`
- **Classes** : `PascalCase`  
Exemples : `MyClass`, `PersonManager`
- **Paquets** : `lowercase`  
Exemples : `com.example.project`


### Indentation et espacement

- **Indentation** : 2 espaces (pas de tabulations)
- **Point-virgule** : obligatoire à la fin de chaque instruction
- G**uillemets** : doubles " pour les chaînes (`String`), simples `'` uniquement pour les caractères (`char`)
- **Longueur maximale des lignes** : 120 caractère

### Commentaires

- Utiliser `//` pour les commentaires courts
- Utiliser `/* ... */` pour les blocs de commentaires
- Les commentaires doivent expliquer le pourquoi, pas le quoi

```java
// Mauvaise pratique : on force le recalcul
// Bonne pratique : recalcul nécessaire après modification des paramètres
```

## Git et commits

Messages de commit  
Format : ``type(scope): description``  
Types :

- `feat`: nouvelle fonctionnalité
- `fix`: correction de bug
- `docs`: documentation
- `style`: formatage, point-virgules manquants
- `refactor`: refactoring du code
- `test`: ajout/modification de tests
- `chore`: tâches de maintenance

Exemples :

```bash
# ✅ Bons exemples
git commit -m "feat(auth): add user login functionality"
git commit -m "fix(api): handle null response in user endpoint"
git commit -m "docs(readme): update installation instructions"

# ❌ Mauvais exemples  
git commit -m "fix bug"
git commit -m "update code"
```

---

**Guide de style version** : 1.0  
**Dernière mise à jour** : [Date]  
Prochaine révision : [Date]
