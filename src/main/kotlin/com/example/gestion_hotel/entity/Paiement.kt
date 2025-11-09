package com.example.gestion_hotel.entity

import jakarta.persistence.*
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import java.time.LocalDate

/**
 * Cette classe représente un Paiement dans le système de gestion d'hôtel.
 *
 * Chaque paiement est associé à une seule réservation (relation OneToOne).
 * Si la réservation est supprimée, le paiement lié sera supprimé automatiquement grâce au cascade défini côté Réservation.
 *
 * @property id Identifiant unique du paiement (clé primaire).
 * @property montant Montant payé par le client, doit être supérieur à 0.
 * @property datePaiement Date à laquelle le paiement a été effectué.
 * @property modePaiement Mode de paiement (ex: "cash", "carte").
 * @property reservation Réservation liée à ce paiement.
 */
@Entity
class Paiement(
    /** Identifiant auto-incrémenté du paiement */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int = 0,

    /** Montant du paiement (minimum 1 DH) */
    @field:Min(value = 1, message = "Le montant doit être supérieur à 0")
    var montant: Double = 0.0,

    /** Date du paiement, par défaut la date actuelle */
    var datePaiement: LocalDate = LocalDate.now(),

    /** Mode de paiement : cash, carte, virement, etc. */
    @field:NotBlank(message = "Le mode de paiement est obligatoire (ex: cash, carte)")
    var modePaiement: String = "cash",

    /** Réservation associée à ce paiement (relation 1-1) */
    @OneToOne
    @JoinColumn(name = "reservation_id")
    var reservation: Reservation? = null
)
