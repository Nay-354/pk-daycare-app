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

}