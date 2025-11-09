package com.example.gestion_hotel.service

import com.example.gestion_hotel.repository.ChambreRepository
import com.example.gestion_hotel.repository.ReservationRepository
import org.springframework.stereotype.Service
import java.time.temporal.ChronoUnit

/**
 * Service pour gérer les réservations dans le système.
 *
 * Fonctionnalités :
 * - Calcul de la durée d'une réservation
 * - Calcul du total d'une réservation
 * - Annulation d'une réservation
 *
 * @property reservationRepository Repository des réservations.
 * @property chambreRepository Repository des chambres.
 */
@Service
class ReservationService(
    val reservationRepository: ReservationRepository,
    val chambreRepository: ChambreRepository
) {

    /**
     * Calcule la durée d'une réservation en jours.
     *
     * @param id Identifiant de la réservation.
     * @return Durée en jours.
     */
    fun calculerDureeReservation(id: Int): Int {
        val reservations = reservationRepository.findAll()
        val r = reservations.find { it.id == id }
        if (r != null) {
            val jours = ChronoUnit.DAYS.between(r.dateDebut, r.dateFin)
            return jours.toInt()
        }
        return 0
    }

    /**
     * Calcule le montant total d'une réservation.
     *
     * @param id Identifiant de la réservation.
     * @return Montant total de la réservation en DH.
     */
    fun calculerTotalReservation(id: Int): Double {
        val reservations = reservationRepository.findAll()
        val r = reservations.find { it.id == id }
        if (r != null && r.chambre != null) {
            val jours = ChronoUnit.DAYS.between(r.dateDebut, r.dateFin)
            val total = jours * r.chambre!!.prixParNuit
            return total
        }
        return 0.0
    }

    /**
     * Annule une réservation existante et libère la chambre associée.
     *
     * @param id Identifiant de la réservation à annuler.
     */
    fun annulerReservation(id: Int) {
        val reservations = reservationRepository.findAll()
        val r = reservations.find { it.id == id }
        if (r != null) {
            r.chambre?.let {
                it.etat = "libre"
                chambreRepository.save(it)
            }
            reservationRepository.delete(r)
            println("Réservation $id annulée et chambre libérée.")
        } else {
            println("La réservation avec l'ID $id n'existe pas.")
        }
    }
}
