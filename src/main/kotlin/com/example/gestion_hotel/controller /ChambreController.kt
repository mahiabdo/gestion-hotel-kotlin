package com.example.gestion_hotel.controller

import com.example.gestion_hotel.entity.Chambre
import com.example.gestion_hotel.service.ChambreService
import org.springframework.web.bind.annotation.*


/**
 * Cette classe gère les opérations sur les chambres dans le système de l’hôtel.
 *
 * @property chambreService service qui fait la logique des chambres.
 */
@RestController
@RequestMapping("/chambres")
class ChambreController(val chambreService: ChambreService) {
    /**
     * Récupère la liste des chambres disponibles (libres).
     *
     * **Méthode HTTP :** GET
     * **Endpoint :** `/chambres/disponibles`
     *
     * @return Liste des chambres ayant l'état "libre"
     */
    @GetMapping("/disponibles")
    fun getChambresDispo(): List<Chambre> =
        chambreService.chambresDisponibles()

}
