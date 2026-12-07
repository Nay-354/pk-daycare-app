import model.Pokémon
import utils.readNextInt
import utils.readNextLine
import io.github.oshai.kotlinlogging.KotlinLogging
import utils.readNextBoolean

private val logger = KotlinLogging.logger {}



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    logger.info { "Notes App Started" }
    if (noteFile.exists()) load()
    runMenu()
    logger.info { "Notes App Exiting" }
}