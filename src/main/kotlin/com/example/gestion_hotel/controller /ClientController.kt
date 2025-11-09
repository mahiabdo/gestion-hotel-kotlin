package com.example.gestion_hotel.controller

import com.example.gestion_hotel.entity.Client
import com.example.gestion_hotel.entity.Reservation
import com.example.gestion_hotel.service.ClientService
import org.springframework.web.bind.annotation.*

/**
 * Controller REST pour gérer les clients de l'hôtel.
 *
 * Fonctionnalités :
 * - Ajouter de nouveaux clients
 * - Créer des réservations pour un client spécifique
 * - Consulter toutes les réservations d'un client
 *
 * Toutes les opérations sont déléguées au service [ClientService]
 *
 * @property clientService Service qui gère la logique métier des clients
 */
@RestController
@RequestMapping("/clients")
class ClientController(val clientService: ClientService) {

    /**
     * Ajoute un nouveau client dans le système.
     *
     * **HTTP Method:** `POST`
     * **Endpoint:** `/clients`
     *
     * @param client Les informations du client reçues dans le corps de la requête
     * @return Message de confirmation avec le nom et prénom du client ajouté
     */
    @PostMapping
    fun ajouterClient(@RequestBody client: Client): String {
        clientService.ajouterClient(client)
        return "Client ajouté : ${client.nom} ${client.prenom}"
    }

    /**
     * Crée une nouvelle réservation pour un client spécifique.
     *
     * **HTTP Method:** `POST`
     * **Endpoint:** `/clients/{id}/reserver`
     *
     * @param id L'identifiant du client qui effectue la réservation
     * @param reservation Les détails de la réservation reçus dans le corps de la requête
     * @return Message de confirmation indiquant que la réservation a été créée pour le client
     */
    @PostMapping("/{id}/reserver")
    fun reserver(@PathVariable id: Int, @RequestBody reservation: Reservation): String {
        clientService.reserver(id, reservation)
        return "Réservation effectuée pour le client avec l'ID $id"
    }

    /**
     * Récupère toutes les réservations d'un client spécifique.
     *
     * **HTTP Method:** `GET`
     * **Endpoint:** `/clients/{id}/reservations`
     *
     * @param id L'identifiant du client dont on souhaite consulter les réservations
     * @return Liste de toutes les réservations du client
     */
    @GetMapping("/{id}/reservations")
    fun consulterReservations(@PathVariable id: Int): List<Reservation> =
        clientService.consulterReservations(id)
}