package com.example.gestion_hotel.service

import com.example.gestion_hotel.entity.Paiement
import com.example.gestion_hotel.repository.PaiementRepository
import com.example.gestion_hotel.repository.ReservationRepository
import org.springframework.stereotype.Service

/**
 * Service pour gérer la logique métier des paiements.
 *
 * Il permet :
 * - d'effectuer un paiement pour une réservation donnée
 * - de consulter un paiement existant
 *
 * Chaque réservation ne peut avoir qu'un seul paiement.
 *
 * @property paiementRepository Repository pour accéder aux paiements.
 * @property reservationRepository Repository pour accéder aux réservations.
 */
@Service
class PaiementService(
    val paiementRepository: PaiementRepository,
    val reservationRepository: ReservationRepository
) {

    /**
     * Enregistre un nouveau paiement dans la base de données,
     * et le lie à une réservation existante.
     *
     * @param paiement Le paiement à effectuer (doit contenir la réservation liée).
     */
    fun effectuerPaiement(paiement: Paiement): String {
        val reservationId = paiement.reservation?.id ?: return "Aucune réservation liée à ce paiement."
        val reservation = reservationRepository.findById(reservationId).orElse(null) ?: return "Réservation introuvable."

        if (reservation.paiement != null) {
            return "Cette réservation a déjà un paiement associé."
        }

        reservation.paiement = paiement
        paiement.reservation = reservation
        paiementRepository.save(paiement)

        return "Paiement effectué : ${paiement.montant} DH (${paiement.modePaiement})."
    }


    /**
     * Récupère un paiement par son identifiant.
     *
     * @param id L'identifiant du paiement à consulter.
     * @return L'objet Paiement correspondant, ou null s'il n'existe pas.
     */
    fun consulterPaiement(id: Int): Paiement? {
        val paiements = paiementRepository.findAll()
        return paiements.find { it.id == id }
    }
}
