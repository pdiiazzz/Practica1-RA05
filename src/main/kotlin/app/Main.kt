package app

import core.Biblioteca
import models.Llibre
import models.Persona
import utils.BibliotecaStorage
import utils.Utils

/**
 * Menú General Programa */
fun mostrarMenu() {
    println(
        """
        
        -------------------------------
        GESTIÓ DE BIBLIOTECA
        -------------------------------
        1. Registrar llibre
        2. Registrar lector
        3. Prestar llibre
        4. Retornar llibre
        5. Llistar llibres disponibles
        6. Cercar llibres per autor
        0. Sortir
        -------------------------------
        """.trimIndent()
    )
}

/**
 * Menú Registrar Llibre */
fun registrarLlibre(biblioteca: Biblioteca) {
    print("Títol: ")
    val titol = readln()

    if (titol.isEmpty()) {
        println("El títol no pot ser buit.")
        return
    }

    print("Autor: ")
    val autor = readln()

    if (autor.isEmpty()) {
        println("L'autor no pot ser buit.")
        return
    }

    // Pregunta el ISBN del Llibre
    print("ISBN: ")
    val isbn = readln()

    if (isbn.isEmpty()) {
        println("El ISBN no pot ser buit.")
        return
    }

    // Aplica el ISBN del llibre en la creació de l'objecte del Llibre
    val llibre = Llibre(isbn , titol, autor)

    biblioteca.afegirLlibre(llibre)
}

/**
 * Menú Registrar Lector */
fun registrarLector(biblioteca: Biblioteca) {
    print("Nom del lector: ")
    val nom = readln()

    if (nom.isEmpty()) {
        println("Has d'afegir un nom al lector.")
        return
    }

    println("Ide pel lector: ")
    val id = readln()

    if (id.isEmpty()) {
        println("Has d'afegir un id al lector.")
        return
    }

    // Creació d'objecte de Lector
    val lector = Persona.Lector(id, nom)

    biblioteca.registrarLector(lector)
}

/**
 * Prestar Llibre */
fun prestarLlibre(biblioteca: Biblioteca) {
    println("Seguidament es mostren els llibres disponibles.")
    biblioteca.llistarDisponibles()
    println()

    // Demana l'ID del Llibre
    print("ID del llibre: ")
    val idLlibre = readln()

    val llibre = biblioteca.cataleg.find { it.id.equals(idLlibre) }

    if (llibre == null) {
        println("Llibre no trobat.")
        return
    }

    // Demana l'ID del
    print("ID del usuari al que se li asigna: ")
    val idUser = readln()

    val user = biblioteca.lectors.find { it.id.equals(idUser) }

    if (user == null) {
        println("Usuari no trobat")
        return
    }

    if (llibre.prestat) {
        println("El llibre ja està prestat.")
        return
    }

    user.prestarLlibre(llibre)
    println("Llibre prestat correctament.")
}

/**
 * Menú Retornar Llibre */
fun retornarLlibre(biblioteca: Biblioteca) {
    print("ISBN del llibre: ")
    val isbn = readln()

    val llibre = biblioteca.cataleg.find { it.id.equals(isbn) }

    if (llibre == null || !llibre.prestat) {
        println("El llibre no està disponible o prestat.")
        return
    }

    print("Id del usuari: ")
    val idUsu = readln()

    val usuari = biblioteca.lectors.find { it.id.equals(idUsu) }

    if (usuari == null) {
        println("L'usuari no s'ha trobat.")
        return
    }

    usuari.retornarLlibre(llibre)
}

/**
 * Menú Cercar Per Autor */
fun cercarPerAutor(biblioteca: Biblioteca) {
    print("Autor: ")
    val autor = readln()

    val resultats = biblioteca.cercarPerAutor(autor)

    if (resultats.isEmpty()) {
        println("No s'han trobat llibres d'aquest autor.")
    } else {
        resultats.forEach {
            println(it.info())
        }
        println("Total: ${Utils.comptarPerAutor(resultats, autor)}")
    }
}

/**
 * Funció Main */
fun main() {
    val biblioteca = BibliotecaStorage.carregarJSON() // Canvi en el storage, ara va per JSON
    var opcio: Int

    do {
        mostrarMenu()
        opcio = readln().toIntOrNull() ?: -1

        when (opcio) {
            1 -> registrarLlibre(biblioteca)
            2 -> registrarLector(biblioteca)
            3 -> prestarLlibre(biblioteca)
            4 -> retornarLlibre(biblioteca)
            5 -> biblioteca.llistarDisponibles()
            6 -> cercarPerAutor(biblioteca)
            0 -> println("\nSORTINT...\nGuardant totes les dades de l'aplicació...")
            else -> println("Opció no vàlida.")
        }
    } while (opcio != 0)

    BibliotecaStorage.desarJSON(biblioteca) // Canvi en el storage, ara va per JSON
}
