package models

/**
 * Representa un llibre del catàleg de la biblioteca.
 */
class Llibre(
    val id: String,
    val titol: String,
    val autor: String
) {
    /**
     * Indica si el llibre està prestat o no.
     * El setter és privat: només la mateixa classe pot canviar aquest valor.
     */
    var prestat: Boolean = false
        private set

    constructor(id: String, titol: String, autor: String, prestat: Boolean = false) : this(id, titol, autor){
        this.prestat = prestat
    }
    /**
     * Propietat calculada: un llibre està disponible quan NO està prestat.
     */
    val disponible: Boolean
        get() = !prestat

    /**
     * Retorna un text descriptiu del llibre.
     */
    fun info(): String {
        val estat = if (prestat) "PRESTAT" else "DISPONIBLE"
        return "Llibre: \"$titol\", autor: $autor, estat: $estat, isbn (id): $id"
    }

    /**
     * Marca el llibre com a prestat.
     */
    fun prestar(): Unit {
        if (!prestat) {
            prestat = true
        }
    }

    /**
     * Marca el llibre com a retornat.
     */
    fun retornar(): Unit {
        if (prestat) {
            prestat = false
        }
    }
}
