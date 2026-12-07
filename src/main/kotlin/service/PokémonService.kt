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
}