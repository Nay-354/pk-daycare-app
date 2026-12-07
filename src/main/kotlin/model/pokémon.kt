package model


    data class Pokémon(
        var id: Int = 0,
        var name: String = "",
        var type: String = "",
        var height: Int = 0,
        var weight: Int = 0,
        var birthday: String = "",
        var owner: String = "",
        var insurance: Boolean = false,
        var isArchived: Boolean = false
    ){
        override fun toString(): String {
            return "$id : " +
                    "$name | " +
                    "$type | " +
                    "$height | " +
                    "$weight | " +
                    "$birthday | " +
                    "$owner | " +
                    "$insurance |" +
                    "$isArchived |"
        }
    }
