package com.example.gestion_hotel.repository

import com.example.gestion_hotel.entity.Paiement
import org.springframework.data.jpa.repository.JpaRepository

/**
 * Cette interface représente un repository pour les entités Paiement.
 *
 * Elle étend [JpaRepository] pour fournir des méthodes de base pour gérer les paiements dans la base de données.
 * Les méthodes courantes incluent :
 * - Trouver un paiement par son ID
 * - Sauvegarder un nouveau paiement
 * - Trouver tous les paiements
 *
 * @param Paiement Le type d'entité géré par ce repository
 * @param Int Le type de l'ID de l'entité
 */
interface PaiementRepository : JpaRepository<Paiement, Int>