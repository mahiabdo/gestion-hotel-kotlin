package com.example.gestion_hotel.service

import com.example.gestion_hotel.entity.Chambre
import com.example.gestion_hotel.repository.ChambreRepository
import org.springframework.stereotype.Service

/**
 * Cette classe représente un service pour gérer les chambres dans le système de gestion d'hôtel.
 *
 * Elle fournit des méthodes pour :
 * - Obtenir la liste des chambres disponibles
 * - Changer l'état d'une chambre
 *
 * Elle utilise le [ChambreRepository] pour interagir avec la base de données.
 *
 * @property chambreRepository Le repository utilisé pour accéder aux données des chambres
 */
@Service
class ChambreService(val chambreRepository: ChambreRepository) {

    /**
     * Récupère la liste des chambres disponibles (état "libre").
     *
     * @return Une liste de chambres disponibles
     */
    fun chambresDisponibles(): List<Chambre> {
        val chambres = chambreRepository.findAll()
        return chambres.filter { it.etat == "libre" } }


}