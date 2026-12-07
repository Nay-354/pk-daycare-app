import model.Pokémon
import utils.readNextInt
import utils.readNextLine
import io.github.oshai.kotlinlogging.KotlinLogging
import utils.readNextBoolean
import java.io.File

val noteFile = File("notes.json")
private val logger = KotlinLogging.logger {}



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    logger.info { "Notes App Started" }
    if (noteFile.exists())
    runMenu()
    logger.info { "Notes App Exiting" }
}


fun mainMenu(): Int {
    print("""
 > ----------------------------------
 > |        NOTE KEEPER APP         |
 > ----------------------------------
 > | NOTE MENU                      |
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
            1 -> addPokémon()
            2 -> listPokémon()
            3 -> updatePokémon()
            4 -> deletePokémon()
            5 -> archivePokémon()
            6 -> searchByContent()

        }
    } while (input != 0)
}

