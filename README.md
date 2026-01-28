\# ☕ Projet Selenium Java Automation



!\[Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge\&logo=java)

!\[Selenium](https://img.shields.io/badge/Selenium-4.x-green?style=for-the-badge\&logo=selenium)

!\[TestNG](https://img.shields.io/badge/TestNG-7.x-red?style=for-the-badge)



\## 📋 Présentation du projet

Ce projet est un framework d'automatisation de tests End-to-End (E2E) pour le site e-commerce \*\*Swag Labs\*\*.

Il est développé en \*\*Java\*\* en utilisant \*\*Selenium WebDriver\*\*, \*\*Maven\*\* et \*\*TestNG\*\*.



L'architecture respecte le modèle \*\*Page Object Model (POM)\*\* pour garantir la maintenance et la lisibilité du code.



\## ⚙️ Stack Technique

\* \*\*Langage :\*\* Java 17

\* \*\*Moteur d'automatisation :\*\* Selenium WebDriver (4.x)

\* \*\*Framework de test :\*\* TestNG

\* \*\*Gestionnaire de dépendances :\*\* Maven

\* \*\*Design Pattern :\*\* Page Object Model (POM)



\## 🏗️ Structure du Projet

```text

Selenium-Java-Project/

│

├── pom.xml                 # Dépendances Maven (Selenium, TestNG...)

├── src/

│   ├── main/java/com/selenium

│   │   ├── config/         # Configuration (URLs, Credentials)

│   │   ├── pages/          # Page Objects (BasePage, LoginPage...)

│   │   └── utils/          # DriverFactory (Options Chrome)

│   └── test/java/com/selenium/tests

│       └── EndToEndTest.java  # Scénario de test E2E

