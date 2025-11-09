# 🏨 Projet Gestion d’Hôtel – Kotlin & Spring Boot

## 📘 Description
Ce projet est une **application de gestion d’hôtel** développée avec **Kotlin** et **Spring Boot 3**.  
Elle permet de gérer les **clients**, les **chambres**, les **réservations** et les **paiements** à travers une API REST simple et claire.  
L’application utilise une base de données **H2** embarquée, aucun serveur externe n’est requis.

---

## ⚙️ Fonctionnalités principales

### 👤 Client
- Ajouter un nouveau client.
- Créer et consulter les réservations d’un client.
- Afficher la liste de tous les clients.

### 🛏️ Chambre
- Ajouter et afficher toutes les chambres.
- Lister uniquement les chambres disponibles.

### 📅 Réservation
- Créer une nouvelle réservation.
- Calculer la durée d’un séjour.
- Calculer le total d’une réservation.
- Annuler une réservation (et libérer la chambre associée).

### 💳 Paiement
- Effectuer un paiement lié à une réservation.
- Consulter un paiement spécifique.
- Chaque réservation ne peut avoir **qu’un seul paiement**.

---

## 🧰 Technologies utilisées
| Couche | Technologie |
|--------|-------------|
| **Langage** | Kotlin |
| **Framework** | Spring Boot 3 |
| **Base de données** | H2 (mémoire) |
| **ORM** | Spring Data JPA |
| **Validation** | Jakarta Validation (`@NotBlank`, `@Email`, `@Min`, etc.) |

---

## 🧩 Architecture du projet
Structure en couches claires et séparées :

