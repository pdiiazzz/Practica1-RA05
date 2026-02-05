package utils

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import core.Biblioteca
import models.Llibre
import models.Persona
import storage.LectorDTO
import storage.LlibreDTO
import storage.PrestecDTO
import java.io.File
import storage.BibliotecaDTO

object BibliotecaStorage {
    private const val FILE_NAME = "persistencia.json"
    val gson: Gson = GsonBuilder().setPrettyPrinting().create()

    /**
     * Desar en JSON */
    fun desarJSON(biblioteca: Biblioteca): Unit {
        val llibresDTO = mutableListOf<LlibreDTO>()
        biblioteca.cataleg.forEach {
            llibresDTO.add(LlibreDTO(it.id, it.titol, it.autor, it.prestat))
        }

        val lectorsDTO = mutableListOf<LectorDTO>()
        biblioteca.lectors.forEach {
            lectorsDTO.add(LectorDTO(it.id, it.nom))
        }

        val prestecsDTO = mutableListOf<PrestecDTO>()
        biblioteca.lectors.forEach { lector ->
            lector.returnLlibresPrestats().forEach { llibre ->
                prestecsDTO.add(PrestecDTO(lector.id,llibre.id ))
            }
        }

        val bibliotecaDTO = BibliotecaDTO(llibresDTO, lectorsDTO, prestecsDTO)

        val json = gson.toJson(bibliotecaDTO)

        File("$FILE_NAME").writeText(json)
    }

    /**
     * Carregar amb JSON */
    fun carregarJSON(): Biblioteca {
        val file = File(FILE_NAME)

        // Crea l'arxiu si no existeix
        if (!file.exists()) {
            file.createNewFile()
            return Biblioteca()
        }

        // Si està buit tampoc llegir, s'utilitza comparació amb Long
        if (file.length() == 0L) {
            return Biblioteca()
        }

        val textJson = File("$FILE_NAME").readText()
        val dtoBiblio = gson.fromJson(textJson, BibliotecaDTO::class.java)

        val biblioteca = Biblioteca()

        dtoBiblio.cataleg.forEach {
            biblioteca.retornarCataleg().add(Llibre(it.id, it.titol, it.autor, it.prestat))
        }

        dtoBiblio.lectors.forEach {
            biblioteca.retornarLectors().add(Persona.Lector(it.id, it.nom))
        }

        dtoBiblio.prestecs.forEach { prestecDTO ->
            val llibre = biblioteca.retornarCataleg().find { it.id == prestecDTO.idLlibre }
            val lector = biblioteca.retornarLectors().find { it.id == prestecDTO.idLector }

            if (llibre != null && lector != null) {
                lector.prestarLlibre(llibre, desDeJSON = true)
            } else {
                println("Llibre o lector no trobat (LlibreID=${prestecDTO.idLlibre}, LectorID=${prestecDTO.idLector})")
            }
        }

        return biblioteca
    }

}