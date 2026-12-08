package service

import model.Pokémon
import model.Trainer
import persistence.Serializer

class TrainerService (serializerType: Serializer) {
    private var serializer: Serializer = serializerType

    private var trainers = ArrayList<Trainer>()
    private var lastId = 0
    private fun getId(): Int = lastId++

    fun addTrainer(trainer: Trainer) {
        trainer.id = getId()
        trainers.add(trainer)
    }

    fun getTrainer(): List<Trainer> {
        return trainers
    }

    fun findTrainerById(id: Int): Trainer? {
        return trainers.find { it.id == id }
    }

    fun updateTrainer(id: Int, updated: Trainer): Boolean {
        val index = trainers.indexOfFirst { it.id == id }
        if (index != -1) {
            updated.id = id
            trainers[index] = updated
            return true
        }
        return false
    }

    fun deleteTrainer(id: Int): Boolean {
        return trainers.removeIf { it.id == id }
    }

    fun searchTrainersByContent(content: String) = trainers
        .filter { trainer -> ((trainer.name.contains(content, ignoreCase = true)))
}

    fun load(){
        val array = serializer.read(Array<Trainer>::class.java)
        trainers = array.toCollection(ArrayList())
        lastId = (trainers.maxOfOrNull { it.id }?:-1) + 1
    }

    fun store() {
        serializer.write(trainers)

    }
}