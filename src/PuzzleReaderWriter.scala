import scala.io.Source


object PuzzleParser {

  var startPoint = 0

  def dataParser(filePath: String): Array[Array[String]] = {
    val lines = Source.fromFile(filePath).getLines()

    var gridIndex = 0
    var parsing = false
    val data = lines.filter { line =>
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
        line.split("\\s+")
      }.toArray
    startPoint+=1
    data
  }
  def gridIdentifier(data: Array[Array[String]]): (Array[Int], Array[Int], Array[Array[String]], Int, Int) = {
    val hintRow_X: Array[Int] = data.head.map(_.toInt)
    val hintRow_Y: Array[Int] = data.map(row => row.last.toInt)
    val tmpGrid = data.tail.map(row => row.dropRight(1))
    val size_X = hintRow_X.length
    val size_Y = hintRow_Y.length

    (hintRow_X, hintRow_Y, tmpGrid, size_X, size_Y)
  }

  def ConvertGridToNode(tmpGrid: Array[Array[String]]): Array[Array[Node]] = {
    tmpGrid.map(row => row.map(cell => {
      cell match {
        case "║" => Node(Direction = 1, Status = 1)
        case "═" => Node(Direction = 2, Status = 1)
        case "╝" => Node(Direction = 3, Status = 1)
        case "╚" => Node(Direction = 4, Status = 1)
        case "╗" => Node(Direction = 5, Status = 1)
        case "╔" => Node(Direction = 6, Status = 1)
        case "_" => Node()
      }
    }))
  }

  def PuzzleCreator(size_X: Int, size_Y: Int, grid: Array[Array[Node]], hintRow_X: Array[Int], hintRow_Y: Array[Int]): Puzzle = {
    Puzzle(size_X = size_X, size_Y = size_Y, Grid = grid, HintRow = hintRow_X, HintCol = hintRow_Y)
  }


  def main(args: Array[String]): Unit = {
    val filePath = "puzzle_unsolved.txt"
    val data = dataParser(filePath)
    val (hintRow_X, hintRow_Y, tmpGrid, size_X, size_Y) = gridIdentifier(data)
    val grid = ConvertGridToNode(tmpGrid)
    val puzzle = PuzzleCreator(size_X, size_Y, grid, hintRow_X, hintRow_Y)
    for (row <- grid) {
      println(row.mkString("[", " ", "]"))
    }
  }
}
