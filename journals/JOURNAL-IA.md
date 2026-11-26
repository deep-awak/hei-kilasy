# Journal IA — Kilasy

Outil utilisé : Gemini, dans VS Code

## Changement : Implémentation de la pénalité de retard (C1)

### Échange 1 — Analyse du projet et compréhension du besoin 10:30
**Demande :** « Analyse le projet pour m'aider à le comprendre en tant qu'étudiant et développeur. Identifie le but, les technologies, l'architecture, un flux de requête, et donne une feuille de route d'apprentissage. »
**Proposition :** Analyse complète du projet Spring Boot (Java 21, Maven, PostgreSQL, JDBC Template). Architecture plate (Controllers, Models, SQL scripts). Flux exemple : `GET /exercises` → `ExerciseController` → `JdbcTemplate` → DB.
**Décision :** Validée. Servi de base pour la suite.
**Pourquoi :** Nécessaire pour poser le contexte technique avant de coder.
**Vérification :** Lecture du `pom.xml`, `application.properties`, `schema.sql` et structure des packages confirmée.

### Échange 2 — Explication du `SubmissionController` 10:45
**Demande :** « Explique le code de `SubmissionController.java` comme un mentor pour un étudiant. »
**Proposition :** Explication pédagogique : rôle du contrôleur (POST submit, GET get, PUT grade), détails sur `JdbcTemplate`, `ResponseEntity`, `@PathVariable`, gestion des erreurs (400, 404, 409), envoi d'email. Identification d'un risque IDOR.
**Décision :** Validée. Bonne compréhension acquise.
**Pourquoi :** Comprendre l'existant est crucial avant de le modifier.
**Vérification :** L'étudiant a correctement identifié l'utilité des `?` (injection SQL) et du `PathVariable`.

### Échange 3 — Analyse de la fonctionnalité C1 (Pénalité de retard) 10:50
**Demande :** « Analyse le fonctionnement existant pour la fonctionnalité C1 : pénalité de 10%/jour de retard entamé, max 50%. Identifie les fichiers concernés, trace le parcours de la note, propose un plan minimal sans refactorisation. »
**Proposition :** Identification de 3 points de calcul divergents (`SubmissionController`, `GradeReport`, `CsvExport`). Proposition de créer une classe utilitaire `GradeCalculator` (méthode statique) pour centraliser la logique DRY. Calcul basé sur `ChronoUnit.DAYS.between`.
**Décision :** Plan validé : Création de `GradeCalculator` → MAJ `SubmissionController` → MAJ `GradeReport` → MAJ `CsvExport`.
**Pourquoi :** Évite la duplication de code et les incohérences d'arrondi. Respecte l'architecture existante (pas de nouvelle couche Service imposée).
**Vérification :** Accord sur la logique "jour entamé" (comparaison de `LocalDate`) et le plafond à 5 jours.

## Bilan
- **Fichiers créés :** `src/main/java/hei/school/GradeCalculator.java`
- **Fichiers modifiés :**
  - `src/main/java/hei/school/SubmissionController.java` (méthodes `get`, `grade`)
  - `src/main/java/hei/school/GradeReport.java` (méthode `build`)
  - `src/main/java/hei/school/CsvExport.java` (méthode `export`)
- **Résultat :** La pénalité de retard (10%/jour entamé, max 50%) est appliquée de manière cohérente sur l'ensemble de l'application. La règle métier est centralisée, testable et maintenable. Aucune modification du schéma de base de données n'a été nécessaire.