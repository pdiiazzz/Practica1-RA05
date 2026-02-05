package core

import models.Llibre
import models.Persona


/**
 * Classe que gestiona el catàleg de llibres i els lectors registrats.
 */
class Biblioteca {

    /**
     * Catàleg de llibres de la biblioteca.
     */
    var cataleg: MutableList<Llibre> = mutableListOf()

    /**
     * Lectors registrats a la biblioteca.
     */
    var lectors: MutableList<Persona.Lector> = mutableListOf()

    /**
     * Afegeix un llibre al catàleg.
     */
    fun afegirLlibre(llib: Llibre) {
        for (x in cataleg) {
            if (llib.id == x.id){
                println("El llibre té un identificador repetit amb un altre!")
                return
            }
        }
        cataleg.add(llib)
        println("Afegit al catàleg: ${llib.info()}")
    }

    /**
     * Registra un lector a la biblioteca.
     */
    fun registrarLector(lector: Persona.Lector) {
        for (x in lectors){
            if (lector.id == x.id){
                println("El lector no pot tenir el mateix ID que un altre lector.")
                return
            }
        }
        lectors.add(lector)
        println("Lector registrat: ${lector.nom} amb ID ${lector.id}")
    }

    /**
     * Mostra només els llibres que NO estan prestats.
     */
    fun llistarDisponibles(): Unit {
        val disponibles = cataleg.filter { it.disponible }
        if (disponibles.isEmpty()) {
            println("No hi ha llibres disponibles ara mateix.")
            return
        } else {
            println("Llibres disponibles al catàleg:")
            disponibles.forEach { llibre ->
                println(" - ${llibre.info()}")
            }
        }
    }

    /**
     * Retorna tots els llibres del catàleg escrits per un autor concret.
     */
    fun cercarPerAutor(autor: String): List<Llibre> {
        return cataleg.filter { it.autor.equals(autor, ignoreCase = true) }
    }

    /**
     * Mostra el catàleg complet (llibres disponibles i prestats).
     */
/*    fun llistarCatalegComplet() {
        if (cataleg.isEmpty()) {
            println("El catàleg és buit.")
        } else {
            println("Catàleg complet de la biblioteca:")
            cataleg.forEach { llibre ->
                println(" - ${llibre.info()}")
            }
        }
    }

    /**
     * Retorna una còpia de només-lectura del catàleg.
     * Serveix per passar la llista a Utils sense exposar la llista interna.
     */
    fun getCataleg(): List<Llibre> = cataleg.toList()*/
    fun retornarCataleg() : MutableList<Llibre> {
        return cataleg
    }
    fun retornarLectors() : MutableList<Persona.Lector> {
        return lectors
    }



}
