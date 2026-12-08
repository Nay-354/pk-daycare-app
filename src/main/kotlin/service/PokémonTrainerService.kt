package service

import model.Pokémon
import model.Trainer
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

    fun updatePokémonToTrainer(trainerId: Int, pokemonId: Int, isComplete: Boolean, isPaid: Boolean): Boolean {
        val link = pokémonTrainers.find {
            it.trainerId == trainerId && it.pokemonId == pokemonId
        } ?: return false

        link.isComplete = isComplete
        link.isPaid = isPaid
        return true
    }

    fun getPokémonIdsForTrainer(trainerId: Int): List<Int> {
        return pokémonTrainers

            .filter { it.trainerId == trainerId }
            .map { it.pokemonId }
    }

    fun calculateCost(trainer: Trainer, pokemon: Pokémon): Int {
        val ratePerSession = if (pokemon.insurance) {
            trainer.costPerSession
        } else {
            trainer.costPerSessionWithoutInsurance
        }

        val completedSessions = pokémonTrainers.count {
            it.trainerId == trainer.id &&
                    it.pokemonId == pokemon.id &&
                    it.isComplete
        }

        return ratePerSession * completedSessions
    }

    fun load(){
        val array = serializer.read(Array<PokémonTrainer>::class.java)
        pokémonTrainers = array.toCollection(ArrayList())
    }

    fun store() {
        serializer.write(pokémonTrainers)
    }
}

