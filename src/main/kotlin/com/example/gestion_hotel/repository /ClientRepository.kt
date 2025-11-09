package com.example.gestion_hotel.repository

import com.example.gestion_hotel.entity.Client
import org.springframework.data.jpa.repository.JpaRepository

/**
 * Cette interface représente un repository pour les entités Client.
 *
 * Elle étend [JpaRepository] pour fournir des méthodes de base pour gérer les clients dans la base de données.
 * Les méthodes courantes incluent :
 * - Trouver un client par son ID
 * - Sauvegarder un nouveau client
 * - Trouver tous les clients
 *
 * @param Client Le type d'entité géré par ce repository
 * @param Int Le type de l'ID de l'entité
 */
interface ClientRepository : JpaRepository<Client, Int>