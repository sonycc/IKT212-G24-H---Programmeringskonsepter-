import scala.io.Source
import java.io.PrintWriter


object AlternativeReaderWriter {



  def readFromFile(filename: String): Array[Puzzle] = {
    val source = Source.fromFile(filename)
    val lines = source.getLines().toArray
    source.close()

    var i = 0
    var puzzles = Array.empty[Puzzle]

    while (i < lines.length) {
      if (lines(i).startsWith("size")) {
        // Extract the size of the puzzle
        val sizeParts = lines(i).split(" ")(1).split("x")
        val sizeX = sizeParts(0).toInt
        val sizeY = sizeParts(1).toInt
        i += 1

        // Read the hint rows
        val hintRow = lines(i).split(" ").map(_.toInt)
        i += 1

        // Read the grid and hint columns
        val grid = Array.ofDim[Node](sizeX, sizeY)
        val hintCol = Array.ofDim[Int](sizeY)

        for (row <- 0 until sizeX) {
          val parts = lines(i).split(" ")
          for (col <- 0 until sizeY) {
            parts(col) match {
              case "║" => Node(Direction = NodeDirection.Vertical,    Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed) ,  South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Impossible), West = Cardinal(CardinalStatus.Impossible))
              case "═" => Node(Direction = NodeDirection.Horizontal,  Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Confirmed),  West = Cardinal(CardinalStatus.Confirmed))
              case "╚" => Node(Direction = NodeDirection.NE,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed),  South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Confirmed), West = Cardinal(CardinalStatus.Impossible))
              case "╝" => Node(Direction = NodeDirection.NW,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Confirmed),  South = Cardinal(CardinalStatus.Impossible),  East = Cardinal(CardinalStatus.Impossible),  West = Cardinal(CardinalStatus.Confirmed))
              case "╔" => Node(Direction = NodeDirection.SE,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Confirmed), West = Cardinal(CardinalStatus.Impossible))
              case "╗" => Node(Direction = NodeDirection.SW,          Status = NodeStatus.Set, North = Cardinal(CardinalStatus.Impossible), South = Cardinal(CardinalStatus.Confirmed),   East = Cardinal(CardinalStatus.Impossible),  West = Cardinal(CardinalStatus.Confirmed))
              case "_" => Node()
              case _ =>
                throw new IllegalArgumentException(s"Unknown symbol: ")
            }
          }
          i += 1
        }

        // Create a new Puzzle object and add it to the array
        val puzzle = Puzzle(sizeX, sizeY, grid, hintRow, hintCol)
        puzzles = puzzles :+ puzzle
      }
      i += 1
    }

    puzzles
  }



  def writeToFile(filename: String, puzzles: Array[Puzzle]): Unit = {
    val writer = new PrintWriter(filename)

    writer.println(s"puzzles ${puzzles.length}")

    puzzles.foreach { puzzle =>
      // Write the size of the puzzle
      writer.println(s"size ${puzzle.size_X}x${puzzle.size_Y}")

      // Write the hint column
      writer.println(puzzle.HintCol.mkString(" "))

      // Write the grid with row hints
      for (row <- 0 until puzzle.size_X) {
        // Get the grid row as a string with characters
        val gridLine = puzzle.Grid(row).map {
          case node if node.Direction == NodeDirection.Vertical => "║"
          case node if node.Direction == NodeDirection.Horizontal => "═"
          case node if node.Direction == NodeDirection.NE => "╚"
          case node if node.Direction == NodeDirection.NW => "╝"
          case node if node.Direction == NodeDirection.SE => "╔"
          case node if node.Direction == NodeDirection.SW => "╗"
          case _ => " " // Use space for nodes that are not set or are empty
        }.mkString(" ")

        // Write the grid row
        writer.println(gridLine)
        // Write the hint row
        writer.println(puzzle.HintRow(row))
      }
    }
    writer.close()
  }
}
