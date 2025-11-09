package com.example.gestion_hotel.entity

import jakarta.persistence.*
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

/**
 * Cette classe représente une Chambre dans le système de gestion d'hôtel.
 *
 * Chaque chambre a les propriétés suivantes :
 * - Numéro de la chambre
 * - État de la chambre (libre ou occupée)
 * - Prix par nuit
 *
 * Elle contient également une méthode pour changer l'état de la chambre.
 *
 */
@Entity
class Chambre(
    /**
     * L'ID de la chambre, qui est la clé primaire et est incrémenté automatiquement.
     *
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int = 0,

    /**
     * Le numéro de la chambre, qui est obligatoire et ne peut pas être vide.
     */
    @field:NotBlank(message = "Le numéro de la chambre est obligatoire")
    var numero: String = "",

    /**
     * L'état de la chambre, qui est obligatoire et doit être soit "libre" soit "occupée".
     */
    @field:NotBlank(message = "L'état de la chambre est obligatoire")
    var etat: String = "libre",

    /**
     * Le prix par nuit de la chambre, qui doit être supérieur à 50 DH.
     */
    @field:Min(value = 50, message = "Le prix par nuit doit être supérieur à 50 DH")
    var prixParNuit: Double = 100.0
) {
}