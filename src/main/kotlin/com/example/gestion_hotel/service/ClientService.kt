package com.example.gestion_hotel.service

import com.example.gestion_hotel.entity.Client
import com.example.gestion_hotel.entity.Reservation
import com.example.gestion_hotel.repository.ChambreRepository
import com.example.gestion_hotel.repository.ClientRepository
import com.example.gestion_hotel.repository.ReservationRepository
import org.springframework.stereotype.Service

/**
 * Cette classe représente un service pour gérer les clients et leurs réservations dans le système de gestion d'hôtel.
 *
 * Elle fournit des méthodes pour :
 * - Ajouter un nouveau client
 * - Effectuer une réservation pour un client
 * - Consulter les réservations d'un client
 *
 * Elle utilise les repositories suivants pour interagir avec la base de données :
 * - [ClientRepository] pour les opérations sur les clients
 * - [ReservationRepository] pour les opérations sur les réservations
 * - [ChambreRepository] pour les opérations sur les chambres
 *
 * @property clientRepository Le repository utilisé pour accéder aux données des clients
 * @property reservationRepository Le repository utilisé pour accéder aux données des réservations
 * @property chambreRepository Le repository utilisé pour accéder aux données des chambres
 */
@Service
class ClientService(
    val clientRepository: ClientRepository,
    val reservationRepository: ReservationRepository,
    val chambreRepository: ChambreRepository
) {

    /**
     * Ajoute un nouveau client dans le système.
     *
     * @param client Le client à ajouter
     */
    fun ajouterClient(client: Client) {
        clientRepository.save(client)
        println("Client ajouté avec succès : ${client.nom}")
    }

    /**
     * Effectue une réservation pour un client donné.
     *
     * Cette méthode :
     * - récupère le client et la chambre à partir des informations fournies,
     * - vérifie leur existence,
     * - s’assure que la chambre est disponible (non occupée),
     * - associe le client à la réservation,
     * - met à jour l’état de la chambre à "occupée",
     * - puis enregistre la réservation et la chambre dans la base de données.
     *
     * Si le client ou la chambre est introuvable, ou si la chambre est déjà occupée,
     * la réservation est annulée et un message d’erreur est affiché dans la console.
     *
     * @param clientId identifiant du client effectuant la réservation
     * @param reservation objet [Reservation] contenant les informations de la réservation
     */
    fun reserver(clientId: Int, reservation: Reservation) {
        // 🔹 نجيب الزبون من قاعدة البيانات
        val client = clientRepository.findAll().find { it.id == clientId }
        if (client == null) {
            println(" Client non trouvé")
            return
        }

        // 🔹 نتحقق واش الزبون اختار غرفة
        val chambre = reservation.chambre
        if (chambre == null) {
            println(" Aucune chambre n’a été sélectionnée")
            return
        }

        // 🔹 نتحقق واش الغرفة فعلاً كاينة فقاعدة البيانات
        val chambreExistante = chambreRepository.findAll().find { it.id == chambre.id }
        if (chambreExistante == null) {
            println(" Chambre introuvable dans la base de données")
            return
        }

        // 🔹 نتحقق من الحالة ديالها
        if (chambreExistante.etat == "occupée") {
            println(" La chambre ${chambreExistante.numero} est déjà occupée")
            return
        }

        // 🔹 نربط ونحفظ
        reservation.client = client
        reservation.chambre = chambreExistante
        chambreExistante.etat = "occupée"

        chambreRepository.save(chambreExistante)
        reservationRepository.save(reservation)

        println(" Réservation effectuée pour ${client.nom}, chambre ${chambreExistante.numero}")
    }


    /**
     * Consulter les réservations d'un client en fonction de son ID.
     *
     * @param clientId L'ID du client dont on veut consulter les réservations
     * @return Une liste des réservations du client
     */
    fun consulterReservations(clientId: Int): List<Reservation> {
        val reservations = reservationRepository.findAll()
        return reservations.filter { it.client?.id == clientId }
    }
}