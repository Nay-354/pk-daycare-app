package model

class PokémonTrainer(
    var trainerId: Int = 0,
    var pokemonId: Int = 0,
    var sessionId: Int = 0,
    var cost: Int = 0,
    var isComplete: Boolean = false,
    var isPaid: Boolean = false
)