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
}