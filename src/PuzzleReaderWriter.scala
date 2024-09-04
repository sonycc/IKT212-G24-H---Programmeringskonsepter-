import scala.io.Source


object PuzzleParser {

  var startPoint = 0

  def parseGrid(filePath: String): Array[Array[String]] = {
    val lines = Source.fromFile(filePath).getLines()

    var gridIndex = 0
    var parsing = false
    val grid = lines.filter { line =>
        if (line.contains("size")) {
          parsing = gridIndex == startPoint
          gridIndex+=1
          false  
        }
        else if (parsing && line.nonEmpty) {
          true
        }
        else {
          false  
        }
      }
      .map { line =>
        line.split("\\s+").toArray
      }
      .toArray
    startPoint+=1
    grid
  }

  def main(args: Array[String]): Unit = {
    val filePath = "src/puzzle_unsolved.txt"
    val grid = parseGrid(filePath)

    for (coloumn <- grid) {
        println(coloumn.mkString("[", " ", "]"))
    }
  }
}
