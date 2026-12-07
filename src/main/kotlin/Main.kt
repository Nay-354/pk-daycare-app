import model.Pokémon
import service.PokémonService
import utils.readNextInt
import utils.readNextLine
import io.github.oshai.kotlinlogging.KotlinLogging
import persistence.JSONSerializer
import utils.readNextBoolean
import java.io.File

val pokemonFile = File("pokémon.json")
val pokemonService = PokémonService(JSONSerializer(pokemonFile))
private val logger = KotlinLogging.logger {}



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    logger.info { "Pokémon Daycare App Started" }
//    if (pokemonFile.exists())
    runMenu()
    logger.info { "Pokémon Daycare App Exiting" }
}


fun mainMenu(): Int {
    print("""
 > ----------------------------------
 > |        POKÉMON DAYCARE APP         |
 > ----------------------------------
 > | POKÉMON MENU                      |
 > |   1) Add a note                |
 > |   2) List notes                |
 > |   3) Update a note             |
 > |   4) Delete a note             |
 > |   5) Archive a note            |
 > |   6) Search by content         |
 > ----------------------------------
 > |   0) Exit                      |
 > ----------------------------------
 > ==>> """.trimMargin(">"))
    return readNextInt("==>> ")
}

fun runMenu (){
    var input : Int
    do {
        input = mainMenu()
        when(input) {
            1 -> addPokemon()
            2 -> listPokemons()
            3 -> updatePokemon()
            4 -> deletePokemon()
            5 -> archivePokemon()
            6 -> searchByContent()

        }
    } while (input != 0)
}

fun addPokemon(){
    val name = readNextLine("Name: ") ?: ""

    val type = readNextLine("Type: ") ?: ""

    val height = readNextInt("Height: ") ?: 1

    val weight = readNextInt("Weight: ") ?: 1

    val birthday = readNextLine("Birthday: ") ?: ""

    val owner = readNextLine("Owner: ") ?: ""

    val insurance = readNextBoolean("Insurance: ") ?: true

    pokemonService.addPokémon(
        Pokémon(0, name, type, height, weight, birthday, owner, insurance)
    )

    println("Note added")
}

fun listPokemons() {
    println(pokemonService.getPokémon())
}

fun updatePokemon() {
    print("Enter ID to update: ")
    val id = readln().toInt()

    val name = readNextLine("Name: ") ?: ""

    val type = readNextLine("Type: ") ?: ""

    val height = readNextInt("Height: ") ?: 1

    val weight = readNextInt("Weight: ") ?: 1

    val birthday = readNextLine("Birthday: ") ?: ""

    val owner = readNextLine("Owner: ") ?: ""

    val insurance = readNextBoolean("Insurance: ") ?: true

    val isArchived = readNextBoolean("Is archived (y/n): ") ?: false

    val updated = Pokémon(id, name, type, height, weight, birthday, owner, insurance, isArchived)

    if (pokemonService.updatePokémon(id, updated)) {
        println("Updated")
    } else {
        println("Not found")
    }
}

fun deletePokemon() {
    print("Enter ID to delete: ")
    val id = readln().toInt()

    if (pokemonService.deletePokémon(id)) {
        println("Deleted")
    } else {
        println("Not found")
    }
}

fun archivePokemon() {
    print("Enter ID to archive: ")
    val id = readln().toInt()

    if (pokemonService.archivePokémon(id)) {
        println("Archived")
    } else {
        println("Not found")
    }
}

fun searchByContent(){
    val content = readNextLine("Enter search criteria: ")

    if (content != ""){
        pokemonService.searchPokémonsByContent(content).forEach {println(it)}
    }

}

