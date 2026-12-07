package model

data class Trainer(
    var id: Int = 0,
    var name: String = "",
    var birthday: String = "",
    var category: String = "",
    var costPerSession: Int = 0,
    var costPerSessionWithoutInsurance: Int = 0,
    var isArchived: Boolean = false
) {
    override fun toString(): String {
        return "$id : " +
                "$name | " +
                "$birthday | " +
                "${category} | " +
                "$costPerSession | " +
                "$costPerSessionWithoutInsurance | " +
                "$isArchived"
    }
}
