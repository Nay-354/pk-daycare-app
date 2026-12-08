package service

import model.Pokémon
import model.PokémonTrainer
import persistence.Serializer

class PokémonTrainerService (serializerType: Serializer) {
    private var serializer: Serializer = serializerType
    private var pokémonTrainers = ArrayList<PokémonTrainer>()

    fun addPokémonToTrainer(trainerId: Int, pokemonId: Int): Boolean {
        if (pokémonTrainers.any {
                it.trainerId == trainerId && it.pokemonId == pokemonId
            }) {
            return false
        }
        pokémonTrainers.add(
            PokémonTrainer(trainerId, pokemonId)
        )
        return true
    }

    fun removePokémonFromTrainer(trainerId: Int, pokemonId: Int): Boolean {
        return pokémonTrainers.removeIf {
            it.trainerId == trainerId && it.pokemonId == pokemonId
        }
    }

    fun getPokémonIdsForTrainer(trainerId: Int): List<Int> {
        return pokémonTrainers

            .filter { it.trainerId == trainerId }
            .map { it.pokemonId }
    }

    fun load(){
        val array = serializer.read(Array<PokémonTrainer>::class.java)
        pokémonTrainers = array.toCollection(ArrayList())
    }

    fun store() {
        serializer.write(pokémonTrainers)
    }
}

