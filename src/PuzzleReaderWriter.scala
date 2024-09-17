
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
    val hintRow: Array[Int] = data.tail.map(row => row.last.toInt)
    val hintCol: Array[Int] = data.head.map(_.toInt)
    val tmpGrid = data.tail.map(row => row.dropRight(1))
    val size_X = hintCol.length
    val size_Y = hintRow.length

    (hintRow, hintCol, tmpGrid, size_X, size_Y)
  }

  def ConvertGridToNode(tmpGrid: Array[Array[String]]): Array[Array[Node]] = {
    tmpGrid.map(row => row.map(cell => {
      cell match {
        case "║" => Node(Direction = NodeDirection.Vertical,    Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed) ,  South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Impossible), West = Cardinal(CardinalStatus.Impossible))
        case "═" => Node(Direction = NodeDirection.Horizontal,  Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Confirmed),  West = Cardinal(CardinalStatus.Confirmed))
        case "╝" => Node(Direction = NodeDirection.SW,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed),  South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Impossible), West = Cardinal(CardinalStatus.Confirmed))
        case "╚" => Node(Direction = NodeDirection.SE,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed),  South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Confirmed),  West = Cardinal(CardinalStatus.Impossible))
        case "╗" => Node(Direction = NodeDirection.NW,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Impossible), West = Cardinal(CardinalStatus.Confirmed))
        case "╔" => Node(Direction = NodeDirection.NE,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Confirmed),  West = Cardinal(CardinalStatus.Impossible))
        case "_" => Node()
        case _ =>
          throw new IllegalArgumentException(s"Unknown symbol: $cell")
      }
    }))

  }

  def PuzzleCreator(size_X: Int, size_Y: Int, grid: Array[Array[Node]], hintRow_X: Array[Int], hintRow_Y: Array[Int]): Puzzle = {
    Puzzle(size_X = size_X, size_Y = size_Y, Grid = grid, HintRow = hintRow_X, HintCol = hintRow_Y)
  }


  def parser(): Puzzle = {
    val filePath = "puzzle_unsolved.txt"
    val data = dataParser(filePath)
    val (hintRow, hintCol, tmpGrid, size_X, size_Y) = gridIdentifier(data)
    val grid = ConvertGridToNode(tmpGrid)
    val puzzle = PuzzleCreator(size_X, size_Y, grid, hintRow, hintCol)
    for (row <- grid) {
      println(row.mkString("[", " ", "]"))
    }
    puzzle
  }

  /*
    def ConvertFinishedToTXT(finishedGrid: Array[Array[Node]]): Array[Array[String]] = {
      finishedGrid.map(row => row.map(cell => {
        cell match {
          case Node(Direction = 1, Status = 1, East = false, West = false) => "║"
          case Node(Direction = 2, Status = 1, North = false, South = false) => "═"
          case Node(Direction = 3, Status = 1, South = false, East = false) => "╝"
          case Node(Direction = 4, Status = 1, South = false, West = false) => "╚"
          case Node(Direction = 5, Status = 1, North = false, East = false) => "╗"
          case Node(Direction = 6, Status = 1, North = false, West = false) => "╔"
          case Node(Direction = 0, status = 2, North = false, South = false, East = false, West = false) => "_"
        }
      }))
    }

    def fileWriter(puzzle_solved: Array[Array[String]], filePath: String): Unit = {
      val file = new File(filePath)
      val writer = new BufferedWriter(new FileWriter(file))

      try{
        puzzle_solved.foreach { row =>
          writer.write(row.mkString(""))
          writer.newLine()
        }
      } finally {
        writer.close()
      }
    }

    def writer(finishedGrid: Array[Array[Node]]): Unit = {
      val puzzle_solved = ConvertFinishedToTXT(finishedGrid)
      fileWriter = fileWriter(puzzle_solved, "puzzle_solved.txt")
    }
  */

}
