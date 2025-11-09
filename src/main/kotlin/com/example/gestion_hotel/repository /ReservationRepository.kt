package com.example.gestion_hotel.repository

import com.example.gestion_hotel.entity.Reservation
import org.springframework.data.jpa.repository.JpaRepository

/**
 * Cette interface représente un repository pour les entités Reservation.
 *
 * Elle étend [JpaRepository] pour fournir des méthodes de base pour gérer les réservations dans la base de données.
 * Les méthodes courantes incluent :
 * - Trouver une réservation par son ID
 * - Sauvegarder une nouvelle réservation
 * - Trouver toutes les réservations
 *
 * @param Reservation Le type d'entité géré par ce repository
 * @param Int Le type de l'ID de l'entité
 */
interface ReservationRepository : JpaRepository<Reservation, Int>