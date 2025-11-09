package com.example.gestion_hotel.entity

import jakarta.persistence.*
import jakarta.validation.constraints.Future
import jakarta.validation.constraints.NotNull
import java.time.LocalDate
import java.time.temporal.ChronoUnit

/**
 * Cette classe représente une Réservation dans le système de gestion d'hôtel.
 *
 * Chaque réservation contient :
 * - une date de début et de fin
 * - une chambre réservée
 * - un client
 * - un paiement unique associé
 *
 * @property id Identifiant unique de la réservation.
 * @property dateDebut Date de début de la réservation.
 * @property dateFin Date de fin de la réservation (doit être dans le futur).
 * @property chambre Chambre associée à la réservation.
 * @property client Client qui a effectué la réservation.
 * @property paiement Paiement unique lié à cette réservation.
 */
@Entity
class Reservation(
    /** Identifiant auto-généré de la réservation */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int = 0,

    /** Date de début de la réservation (obligatoire) */
    @field:NotNull(message = "La date de début est obligatoire")
    var dateDebut: LocalDate = LocalDate.now(),

    /** Date de fin de la réservation (obligatoire, doit être dans le futur) */
    @field:NotNull(message = "La date de fin est obligatoire")
    @field:Future(message = "La date de fin doit être dans le futur")
    var dateFin: LocalDate = LocalDate.now().plusDays(1),

    /** Chambre réservée */
    @ManyToOne
    var chambre: Chambre? = null,

    /** Client ayant effectué la réservation */
    @ManyToOne
    var client: Client? = null
) {
    /** Paiement unique lié à cette réservation (relation OneToOne) */
    @OneToOne(mappedBy = "reservation", cascade = [CascadeType.ALL])
    var paiement: Paiement? = null

    /**
     * Calcule le total de la réservation.
     *
     * @return Montant total = nombre de jours × prix par nuit.
     */
    fun calculerTotal(): Double {
        val jours = ChronoUnit.DAYS.between(dateDebut, dateFin)
        return (chambre?.prixParNuit ?: 0.0) * jours
    }
}
