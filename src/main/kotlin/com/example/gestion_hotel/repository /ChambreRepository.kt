package com.example.gestion_hotel.repository

import com.example.gestion_hotel.entity.Chambre
import org.springframework.data.jpa.repository.JpaRepository

/**
 * Cette interface représente un repository pour les entités Chambre.
 *
 * Elle étend [JpaRepository] pour fournir des méthodes de base pour gérer les chambres dans la base de données.
 * Les méthodes courantes incluent :
 * - Trouver une chambre par son ID
 * - Sauvegarder une nouvelle chambre
 * - Trouver toutes les chambres
 *
 * @param Chambre Le type d'entité géré par ce repository
 * @param Int Le type de l'ID de l'entité
 */
interface ChambreRepository : JpaRepository<Chambre, Int> {
    companion object
}