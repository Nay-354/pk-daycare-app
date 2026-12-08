import model.Pokémon
import model.Trainer
import model.PokémonTrainer
import service.PokémonService
import service.TrainerService
import service.PokémonTrainerService
import utils.readNextInt
import utils.readNextLine
import io.github.oshai.kotlinlogging.KotlinLogging
import persistence.JSONSerializer
import utils.readNextBoolean
import java.io.File

val pokemonFile = File("pokémon.json")
val trainerFile = File("trainer.json")
val pokemonService = PokémonService(JSONSerializer(pokemonFile))
val trainerService = TrainerService(JSONSerializer(trainerFile))
val pokemonTrainerService = PokémonTrainerService(JSONSerializer(File("pokémonTrainerFile.json")))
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
 >               _ - - - _
             - '          ' -
            -                 -
           - - - - - - - - - - - 
 > |        POKÉMON DAYCARE APP         |
 > |      - - - - - (O) - - - - -       |
           -                   -
            -                 -
              - _         _ -
                 ' - - - '
 > ----------------------------------
 > | POKÉMON MENU                       |
 > |   1) Go To Pokémon Menu            |
 > |   2) Go To Trainer Menu            |
 > |   3) Go To PokémonTrainer Menu     |
 > |   4) Save                          |
 > |   5) Load                          |
 > ----------------------------------
 > |   0) Exit                          |
 > ----------------------------------
 > ==>> """.trimMargin(">"))
    return readNextInt("==>> ")
}

fun runMenu (){
    var input : Int
    do {
        input = mainMenu()
        when(input) {
            1 -> runPokémonMenu()
            2 -> runTrainerMenu()
            3 -> runTrainerMenu()
            4 -> save()
            5 -> load()
        }
    } while (input != 0)
}

fun pokémonMenu(): Int {
    print("""
 > ----------------------------------
 >               _ - - - _
             - '          ' -
            -                 -
           - - - - - - - - - - - 
 > |        POKÉMON DAYCARE APP         |
 > |      - - - - - (O) - - - - -       |
           -                   -
            -                 -
              - _         _ -
                 ' - - - '
 > ----------------------------------
 > | POKÉMON MENU                       |
 > |   1) Add a Pokémon                 |
 > |   2) List Pokémons                 |
 > |   3) Update a Pokémon              |
 > |   4) Delete a Pokémon              |
 > |   5) Archive a Pokémon             |
 > |   6) Search by content             |
 > ----------------------------------
 > |   0) Exit                          |
 > ----------------------------------
 > ==>> """.trimMargin(">"))
    return readNextInt("==>> ")
}

fun runPokémonMenu (){
    var input : Int
    do {
        input = pokémonMenu()
        when(input) {
            1 -> addPokemon()
            2 -> listPokemons()
            3 -> updatePokemon()
            4 -> deletePokemon()
            5 -> archivePokemon()
            6 -> searchByContent()
            0 -> {}
        }
    } while (input != 0)
}

fun trainerMenu(): Int {
    print("""
 > ----------------------------------
 >               _ - - - _
             - '          ' -
            -                 -
           - - - - - - - - - - - 
 > |        POKÉMON DAYCARE APP         |
 > |      - - - - - (O) - - - - -       |
           -                   -
            -                 -
              - _         _ -
                 ' - - - '
 > ----------------------------------
 > | TRAINER MENU                       |
 > |   1) Add a Trainer                 |
 > |   2) List Trainers                 |
 > |   3) Update a Trainer              |
 > |   4) Delete a Trainer              |
 > |   5) Search by content             |
 > ----------------------------------
 > |   0) Exit                          |
 > ----------------------------------
 > ==>> """.trimMargin(">"))
    return readNextInt("==>> ")
}

fun pokémonTrainerMenu(): Int {
    print("""
 > ----------------------------------
 >               _ - - - _
             - '          ' -
            -                 -
           - - - - - - - - - - - 
 > |        POKÉMON DAYCARE APP         |
 > |      - - - - - (O) - - - - -       |
           -                   -
            -                 -
              - _         _ -
                 ' - - - '
 > ----------------------------------
 > | POKÉMONTRAINER MENU                       |

 > |   11) Add Pokémon to Trainer       |
 > |   12) Remove Pokémon from Trainer  |
 > |   13) Update Session               |
 > |   14) View Pokémon with a trainer  |
 > |   15) Show Cost                    |
 > ----------------------------------
 > |   0) Exit                          |
 > ----------------------------------
 > ==>> """.trimMargin(">"))
    return readNextInt("==>> ")
}

fun runTrainerMenu (){
    var input : Int
    do {
        input = trainerMenu()
        when(input) {
            1 -> addPokemon()
            2 -> addTrainer()
            3 -> listTrainers()
            4 -> updateTrainer()
            5 -> deleteTrainer()
            6 -> searchTrainerByName()
            0 -> {}
        }
    } while (input != 0)
}

fun runPokémonTrainerMenu (){
    var input : Int
    do {
        input = pokémonTrainerMenu()
        when(input) {
            11 -> addPokemonToTrainer()
            12 -> removePokemonFromTrainer()
            13 -> updatePokemonTrainer()
            14 -> getPokemonsForTrainers()
            15 -> showCost()
             0 -> {}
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

fun addTrainer() {
    val name = readNextLine("Name: ") ?: ""

    val birthday = readNextLine("Birthday: ") ?: ""

    val category = readNextLine("Category: ") ?: ""

    val costPerSession = readNextInt("Cost per session: ") ?: 0

    val costPerSessionWithoutInsurance = readNextInt("Cost per session without insurance: ") ?: 0

    trainerService.addTrainer(
        Trainer(0, name, birthday, category, costPerSession, costPerSessionWithoutInsurance)
    )

    println("Trainer added")
}

fun listTrainers() {
    println(trainerService.getTrainer())
}

fun updateTrainer() {
    print("Enter ID to update: ")
    val id = readln().toInt()

    val name = readNextLine("Name: ") ?: ""

    val birthday = readNextLine("Birthday: ") ?: ""

    val category = readNextLine("Category: ") ?: ""

    val costPerSession = readNextInt("Cost per session: ") ?: 0

    val costPerSessionWithoutInsurance = readNextInt("Cost per session without insurance: ") ?: 0

    val updated = Trainer(0, name, birthday, category, costPerSession, costPerSessionWithoutInsurance)
    if (trainerService.updateTrainer(id, updated)) {
        println("Updated")
    } else {
        println("Not found")
    }
}

fun deleteTrainer() {
    print("Enter ID to delete: ")
    val id = readln().toInt()

    if (trainerService.deleteTrainer(id)) {
        println("Deleted")
    } else {
        println("Not found")
    }
}

fun searchTrainerByName(){
    val content = readNextLine("Enter search criteria: ")

    if (content != ""){
        trainerService.searchTrainersByContent(content).forEach {println(it)}
    }

}

fun addPokemonToTrainer(){
    val trainerId = readNextInt("Enter Trainer ID:")
    if (trainerService.findTrainerById(trainerId) != null) {
        val pokemonId = readNextInt("Enter Pokémon ID:")
        if (pokemonService.findPokémonById(pokemonId) != null) {
            if (pokemonTrainerService.addPokémonToTrainer(trainerId, pokemonId)) {
                println("Added")
            }
            else{
                println("Item is already added to Note")
            }
        }
        else{
            println("Item not found")
        }
    } else {
        println("Note not found")
    }
}

fun removePokemonFromTrainer(){
    val trainerId = readNextInt("Enter Trainer ID:")
    if (trainerService.findTrainerById(trainerId) != null) {
        val pokemonId = readNextInt("Enter Pokémon ID:")
        if (pokemonService.findPokémonById(pokemonId) != null) {
            if (pokemonTrainerService.removePokémonFromTrainer(trainerId, pokemonId)) {
                println("Removed")
            }
            else{
                println("Pokémon is not linked to this Trainer")
            }
        }
        else{
            println("Pokémon not found")
        }
    } else {
        println("Trainer not found")
    }
}

fun getPokemonsForTrainers(){
    val id = readNextInt("Enter Trainer ID: ")
    val pokemonsIds = pokemonTrainerService.getPokémonIdsForTrainer(id)
    if (pokemonsIds.isNotEmpty()){
        pokemonsIds.forEach { pokemonId -> println(pokemonService.findPokémonById(pokemonId)) }
    }
}

fun updatePokemonTrainer(){
    val trainerId = readNextInt("Enter Trainer ID:")
    if (trainerService.findTrainerById(trainerId) != null) {
        val pokemonId = readNextInt("Enter Pokémon ID:")
        if (pokemonService.findPokémonById(pokemonId) != null) {
            val isComplete = readNextBoolean("Is complete: ") ?: false
            val isPaid = readNextBoolean("Is paid: ") ?: false

            if (pokemonTrainerService.updatePokémonToTrainer(trainerId, pokemonId, isComplete, isPaid)) {
                println("Updated")
            }
            else{
                println("Pokémon is not linked to this Trainer")
            }
        }
        else{
            println("Pokémon not found")
        }
    } else {
        println("Trainer not found")
    }
}

fun showCost(){
    val trainerId = readNextInt("Enter Trainer ID:")
    val trainer = trainerService.findTrainerById(trainerId)
    if (trainer != null) {
        val pokemonId = readNextInt("Enter Pokémon ID:")
        val pokemon = pokemonService.findPokémonById(pokemonId)
        if (pokemon != null) {
            val cost = pokemonTrainerService.calculateCost(trainer, pokemon)
            println("Total cost: $cost")
        }
        else{
            println("Pokémon not found")
        }
    } else {
        println("Trainer not found")
    }
}

fun save(){
    try {
        pokemonService.store()
        trainerService.store()
        pokemonTrainerService.store()
    } catch (e: Exception) {
        System.err.println("Error writing to file: $e")
    }
}

fun load() {
    try {
        pokemonService.load()
        trainerService.load()
        pokemonTrainerService.load()
    } catch (e: Exception) {
        System.err.println("Error reading from file: $e")
    }
}

