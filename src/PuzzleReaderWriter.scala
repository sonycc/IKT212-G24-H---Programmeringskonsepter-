import scala.io.Source
import java.io.{File, PrintWriter}

object FileReader {
  def main(args: Array[String]): Unit = {
    // Specify the file path
    val filePath = "puzzle_unsolved.txt"

    // Create a File object
    val file = new File(filePath)

    // Check if the file exists
    if (!file.exists()) {
      println(s"File not found: $filePath")
      println("Creating a new file...")

      // Create the file and write a default message
      try {
        val writer = new PrintWriter(file)
        writer.write("This is a default content. Please replace it with actual puzzle data.")
        writer.close()
        println(s"File created: $filePath")
      } catch {
        case ex: Exception =>
          println(s"An error occurred while creating the file: ${ex.getMessage}")
          sys.exit(1) // Exit the application with an error code
      }
    }
    else{
      // Now try to read the file
      println("File found!")
      try {
        val source = Source.fromFile(filePath)

        // Iterate over each line and print it
        for (line <- source.getLines()) {
          println(line)
        }

        // Close the source
        source.close()
      } catch {
        case ex: Exception =>
          println(s"An error occurred: ${ex.getMessage}")
      }
    }


  }
}
