
import scala.io.Source
import java.io.{BufferedWriter, File, FileWriter}


object PuzzleParser {

  var startPoint = 3
  /*
  0- solved
  1- singles debugger
  2- solved
  3- not solved
  4- solved
  5- solved
  6- not solved
  7- not solved
  8- not solved
  9-
   */

  import scala.io.Source

  def dataParser(filePath: String): Array[Array[String]] = {
    val source = Source.fromFile(filePath)
    try {
      val lines = source.getLines()

      var gridIndex = 0
      var parsing = false
      val data = lines.filter { line =>
          if (line.contains("size")) {
            parsing = gridIndex == startPoint
            gridIndex += 1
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
      startPoint += 1
      data
    } finally {
      source.close()
    }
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
        //╝,╚,╗,╔
        case "║" => Node(Direction = NodeDirection.Vertical,    Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed) ,  South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Impossible), West = Cardinal(CardinalStatus.Impossible))
        case "═" => Node(Direction = NodeDirection.Horizontal,  Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Confirmed),  West = Cardinal(CardinalStatus.Confirmed))
        case "╚" => Node(Direction = NodeDirection.NE,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed),  South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Confirmed), West = Cardinal(CardinalStatus.Impossible))
        case "╝" => Node(Direction = NodeDirection.NW,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed),  South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Impossible),  West = Cardinal(CardinalStatus.Confirmed))
        case "╔" => Node(Direction = NodeDirection.SE,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Confirmed), West = Cardinal(CardinalStatus.Impossible))
        case "╗" => Node(Direction = NodeDirection.SW,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Impossible),  West = Cardinal(CardinalStatus.Confirmed))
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


  def ConvertFinishedGridToTXT(finishedGrid: Array[Array[Node]]): Array[Array[String]] = {
    finishedGrid.map(row => row.map(cell => {
      cell match {
        
        case Node(NodeDirection.Vertical, NodeStatus.Set,
        Cardinal(CardinalStatus.Confirmed),  // North
        Cardinal(CardinalStatus.Impossible), // West
        Cardinal(CardinalStatus.Impossible), // East
        Cardinal(CardinalStatus.Confirmed))  // South
        => "║"

        case Node(NodeDirection.Horizontal, NodeStatus.Set,
        Cardinal(CardinalStatus.Impossible), // North
        Cardinal(CardinalStatus.Confirmed),  // West
        Cardinal(CardinalStatus.Confirmed),  // East
        Cardinal(CardinalStatus.Impossible)) // South
        => "═"

        case Node(NodeDirection.NW, NodeStatus.Set,
        Cardinal(CardinalStatus.Confirmed),  // North
        Cardinal(CardinalStatus.Confirmed),  // West
        Cardinal(CardinalStatus.Impossible), // East
        Cardinal(CardinalStatus.Impossible)) // South
        => "╝"

        case Node(NodeDirection.NE, NodeStatus.Set,
        Cardinal(CardinalStatus.Confirmed),  // North
        Cardinal(CardinalStatus.Impossible), // West
        Cardinal(CardinalStatus.Confirmed),  // East
        Cardinal(CardinalStatus.Impossible)) // South
        => "╚"

        case Node(NodeDirection.SW, NodeStatus.Set,
        Cardinal(CardinalStatus.Impossible), // North
        Cardinal(CardinalStatus.Confirmed),  // West
        Cardinal(CardinalStatus.Impossible), // East
        Cardinal(CardinalStatus.Confirmed))  // South
        => "╗"

        case Node(NodeDirection.SE, NodeStatus.Set,
        Cardinal(CardinalStatus.Impossible), // North
        Cardinal(CardinalStatus.Impossible), // West
        Cardinal(CardinalStatus.Confirmed),  // East
        Cardinal(CardinalStatus.Confirmed))  // South
        => "╔"

        case Node(NodeDirection.None, NodeStatus.Impossible,
        Cardinal(CardinalStatus.Impossible), // North
        Cardinal(CardinalStatus.Impossible), // West
        Cardinal(CardinalStatus.Impossible),  // East
        Cardinal(CardinalStatus.Impossible))  // South
        => "X"

        case _ => "_"
      }
    }))
  }

  def formatPuzzle(grid_solved: Array[Array[String]], hintRow: Array[Int], hintCol: Array[Int]): Array[Array[String]] = {
    val gridWithHintRow = grid_solved.zip(hintRow).map {case (row, hint) => row :+ hint.toString }
    val puzzle_finished = Array(hintCol.map(_.toString)) ++ gridWithHintRow
    puzzle_finished.foreach(row => println(row.mkString(" ")))

    puzzle_finished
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

    def writer(puzzle: Puzzle): Unit = {
      val grid_solved = ConvertFinishedGridToTXT(puzzle.Grid)
      val puzzle_finished = formatPuzzle(grid_solved, puzzle.HintRow, puzzle.HintCol)
      fileWriter(puzzle_finished, "puzzle_solved.txt")
    }


}
