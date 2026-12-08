package model

data class PokémonTrainer(
    var sessionId: Int = 0,
    var trainerId: Int = 0,
    var pokemonId: Int = 0,
    var cost: Int = 0,
    var isComplete: Boolean = false,
    var isPaid: Boolean = false
) {
    override fun toString(): String {
        return "$sessionId : " +
                "$trainerId | " +
                "$pokemonId | " +
                "$cost | " +
                "$isComplete | " +
                "$isPaid"
    }
}