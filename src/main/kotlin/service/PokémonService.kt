package service

import model.Pokémon
import persistence.Serializer

class PokémonService(serializerType: Serializer) {

    private var serializer: Serializer = serializerType

    private var pokémons = ArrayList<Pokémon>()
    private var lastId = 0
    private fun getId(): Int = lastId++

    fun addPokémon(pokémon: Pokémon) {
        pokémon.id = getId()
        pokémons.add(pokémon)
    }

    fun getPokémon(): List<Pokémon> {
        return pokémons
    }

    fun findPokémonById(id: Int): Pokémon? {
        return pokémons.find { it.id == id }
    }

    fun updatePokémon(id: Int, updated: Pokémon): Boolean {
        val index = pokémons.indexOfFirst { it.id == id }
        if (index != -1) {
            updated.id = id
            pokémons[index] = updated
            return true
        }
        return false
    }

    fun deletePokémon(id: Int): Boolean {
        return pokémons.removeIf { it.id == id }
    }

    fun archivePokémon(id: Int): Boolean {
        for (pokémon in pokémons) {
            if (pokémon.id == id && !pokémon.isArchived) {
                pokémon.isArchived = true
                return true
            }
        }
        return false
    }

    fun searchPokémonsByContent(content: String) = pokémons
        .filter { pokémon -> ((pokémon.name.contains(content, ignoreCase = true)
                || (pokémon.type.contains(content, ignoreCase = true))))}
}