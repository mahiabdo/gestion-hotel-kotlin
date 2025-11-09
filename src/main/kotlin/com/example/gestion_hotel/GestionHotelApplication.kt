package com.example.gestion_hotel

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

/**
 * Classe principale de l'application de gestion d'hôtel.
 *
 * Cette classe est annotée avec [@SpringBootApplication] pour activer les configurations automatiques de Spring Boot.
 * Elle contient également la fonction `main` qui est le point d'entrée de l'application.
 */
@SpringBootApplication
class GestionHotelApplication

/**
 * Point d'entrée de l'application.
 *
 * Cette fonction lance l'application de gestion d'hôtel en utilisant Spring Boot.
 *
 * @param args Arguments de la ligne de commande (non utilisés dans cette application)
 */
fun main(args: Array<String>) {
	runApplication<GestionHotelApplication>(*args)
}