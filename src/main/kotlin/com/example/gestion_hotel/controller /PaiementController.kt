package com.example.gestion_hotel.controller

import com.example.gestion_hotel.entity.Paiement
import com.example.gestion_hotel.service.PaiementService
import org.springframework.web.bind.annotation.*

/**
 * Contrôleur REST pour gérer les paiements dans le système.
 *
 * Fournit les opérations suivantes :
 * - Effectuer un paiement
 * - Consulter un paiement
 *
 * @property paiementService Service contenant la logique des paiements.
 */
@RestController
@RequestMapping("/paiements")
class PaiementController(val paiementService: PaiementService) {

    /**
     * Effectue un nouveau paiement et l'enregistre dans la base.
     *
     * **Méthode HTTP :** POST
     * **Endpoint :** `/paiements`
     *
     * @param paiement Données du paiement (inclut la réservation associée).
     * @return Message de confirmation.
     */
    @PostMapping
    fun effectuer(@RequestBody paiement: Paiement): String {
        return paiementService.effectuerPaiement(paiement)
    }


    /**
     * Consulte un paiement existant selon son ID.
     *
     * **Méthode HTTP :** GET
     * **Endpoint :** `/paiements/{id}`
     *
     * @param id Identifiant du paiement.
     * @return Objet Paiement s'il existe, sinon null.
     */
    @GetMapping("/{id}")
    fun consulter(@PathVariable id: Int): Paiement? {
        return paiementService.consulterPaiement(id)
    }
}
