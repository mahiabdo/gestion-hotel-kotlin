package com.example.gestion_hotel.entity

import jakarta.persistence.*
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

/**
 * Cette classe représente un Client dans le système de gestion d'hôtel.
 *
 * Chaque client a les propriétés suivantes :
 * - Nom
 * - Prénom
 * - Email
 * - Téléphone
 *
 * Toutes ces propriétés sont obligatoires et doivent respecter certaines contraintes de validation.
 *
 */
@Entity
class Client(
    /**
     * L'ID du client, qui est la clé primaire et est incrémenté automatiquement.
     *
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int = 0,

    /**
     * Le nom du client, qui est obligatoire et ne peut pas être vide.
     */
    @field:NotBlank(message = "Le nom ne doit pas être vide")
    var nom: String = "",

    /**
     * Le prénom du client, qui est obligatoire et ne peut pas être vide.
     */
    @field:NotBlank(message = "Le prénom ne doit pas être vide")
    var prenom: String = "",

    /**
     * L'email du client, qui est obligatoire et doit être valide.
     */
    @field:Email(message = "L'email n'est pas valide")
    var email: String = "",

    /**
     * Le numéro de téléphone du client, qui est obligatoire.
     */
    @field:NotBlank(message = "Le téléphone est obligatoire")
    var telephone: String = ""
)