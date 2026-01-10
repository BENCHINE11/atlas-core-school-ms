# 📚 School Management System  
**Version : 1.0.0**

Application Web de gestion scolaire développée avec **Spring Boot** et **Thymeleaf**, couvrant l’ensemble du périmètre fonctionnel défini dans le cahier des charges du projet *Architectures JEE*.

---

## 🏷️ Statut du projet
- ✅ Version stable **V1**
- ✅ Fonctionnalités du périmètre initial entièrement implémentées
- ✅ Tests unitaires et tests d’intégration réalisés
- ✅ Rapport final et annexes disponibles

---

## 📂 Structure documentaire
```yaml
📁 project-root
├── 📁 src
├── 📁 target
│ └── 📁 site
│ └── 📁 jacoco → Rapport de couverture de tests
├── 📁 docs
│ ├── 📄 Rapport_Final.pdf
│ ├── 📄 Cahier_des_charges.pdf
│ ├── 📄 Cas_d_utilisation.pdf
│ ├── 📄 Diagramme_de_classes.png
│ └── 📄 Autres_annexes.pdf
└── README.md
```

## 📌 **Emplacement du rapport final et des documents annexes**  
→ `docs/`

---

## ⚙️ Fonctionnalités couvertes

| Module                    | Fonctionnalités principales                         | Statut |
|---------------------------|------------------------------------------------------|--------|
| Gestion des élèves        | CRUD Élève, affectation à une filière               | ✅ |
| Gestion des filières      | CRUD Filière, contraintes d’intégrité               | ✅ |
| Gestion des cours         | CRUD Cours, association filière                     | ✅ |
| Dossiers administratifs   | Création et liaison avec les élèves                 | ✅ |
| Validation métier         | Règles de gestion et exceptions contrôlées           | ✅ |
| Tests unitaires           | Repositories, services                               | ✅ |
| Tests d’intégration       | Scénarios fonctionnels complets                     | ✅ |
| Couverture de code        | JaCoCo                                              | ✅ |

---

## ▶️ Lancer le projet

### Prérequis
- Java 17+
- Maven 3.9+
- MySQL (prod/dev)
- H2 Database (tests)

### Démarrage
```bash
mvn clean spring-boot:run
```

### 📍 Application accessible sur :
`http://localhost:8080`

## 🧪 Tests
#### **Lancer les tests automatiques**
```bash
mvn test
```
#### **Générer le rapport JaCoCo**
```bash
mvn clean verify
```
#### **Ouvrir le rapport de couverture**
Ouvrir dans un navigateur :

```bash
target/site/jacoco/index.html
```

---
## Tests manuels (scénarios principaux)
1. Accéder à la page d’accueil
1. Créer une filière
1. Créer un élève et l’affecter à une filière
1. Créer un cours lié à une filière
1. Créer un dossier administratif pour un élève
1. Tester la suppression avec contraintes (ex. filière référencée)

## 🧭 Navigation dans l’application
- Menu principal
  - Élèves
  - Filières
  - Cours
- Accès CRUD via vues Thymeleaf
- Messages d’erreur et validations affichés côté interface

## Diagramme de classes
Le diagramme de classes est disponible dans :
`docs/Diagramme_de_classes.png`
(Capture issue de l’outil IDE représentant les entités JPA et leurs relations)

## 👤 Auteur
**BENCHINE Abdelilah**
Étudiant ingénieur – Génie Informatique
ENSA de Tanger
Année universitaire : **2025–2026**

## 🚀 Améliorations futures (perspectives)
- Authentification & gestion des rôles (Admin / Scolarité)
- Pagination et recherche avancée
- Exposition d’API REST
- Dockerisation de l’application
- Déploiement cloud
- Tests End-to-End (Selenium / Playwright)
- Tableau de bord statistique

## 📄 Licence & cadre académique
Projet réalisé dans un cadre pédagogique pour le module **Architectures JEE**.
