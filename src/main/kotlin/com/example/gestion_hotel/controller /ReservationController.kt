package com.example.gestion_hotel.controller

import com.example.gestion_hotel.service.ReservationService
import org.springframework.web.bind.annotation.*

/**
 * Contrôleur REST principal pour la gestion des réservations dans le système de gestion d'hôtel.
 *
 * Ce contrôleur fournit plusieurs points d'accès pour :
 * - calculer la durée d'une réservation,
 * - calculer le total à payer,
 * - annuler une réservation existante.
 *
 * Toutes les opérations reposent sur le service [ReservationService].
 *
 * @property reservationService service métier pour la gestion des réservations
 */
@RestController
@RequestMapping("/reservations")
class ReservationController(val reservationService: ReservationService) {

    /**
     * Récupère la durée totale d'une réservation spécifique, exprimée en jours.
     *
     * Cette méthode appelle le service pour calculer la différence entre la date d'arrivée
     * et la date de départ de la réservation.
     *
     * @param id identifiant unique de la réservation
     * @return une chaîne indiquant la durée de la réservation en jours
     */
    @GetMapping("/{id}/duree")
    fun duree(@PathVariable id: Int): String {
        val jours = reservationService.calculerDureeReservation(id)
        return "Durée de la réservation: $jours jours"
    }

    /**
     * Calcule le montant total dû pour une réservation donnée.
     *
     * Le calcul prend en compte la durée du séjour et le tarif de la chambre réservée.
     *
     * @param id identifiant unique de la réservation
     * @return une chaîne contenant le total à payer en dirhams (DH)
     */
    @GetMapping("/{id}/total")
    fun total(@PathVariable id: Int): String {
        val total = reservationService.calculerTotalReservation(id)
        return "Total de la réservation $id : $total DH"
    }

    /**
     * Annule une réservation existante selon son identifiant.
     *
     * Cette opération supprime ou marque la réservation comme annulée dans le système.
     *
     * @param id identifiant unique de la réservation
     * @return un message confirmant l’annulation
     */
    @DeleteMapping("/{id}")
    fun annuler(@PathVariable id: Int): String {
        reservationService.annulerReservation(id)
        return "Réservation $id annulée"
    }
}
