
import scala.io.Source
import java.io.{BufferedWriter, File, FileWriter}


object PuzzleReaderWriter {

  var startPoint = 0
  var sourceFilePath: String = ""
  var outputFilePath: String = ""
  /*
  0- solved
  1- debugger
  2- solved
  3- not solved
  4- solved
  5- solved
  6- not solved
  7- not solved
  8- not solved
  9-
   */


  def initReaderWriter(inFile: String, outFile: String): Unit = {
    sourceFilePath = inFile
    outputFilePath = outFile
  }

  def printFileContents(): Unit = {
    println("##File content START##")
    val source = Source.fromFile(sourceFilePath)
    source.getLines().foreach(println)
    source.close()
    println("##File content END##")
  }

  def closeInput(): Unit = {

  }

  def closeOutput(): Unit = {

  }

  def getNumberOfPuzzle(): Int = {

    try {
      var source = Source.fromFile(sourceFilePath)
      val firstLine = source.getLines().next() // Get the first line of the file
      val numberOfPuzzles = firstLine.split("\\s+")(1).toInt // Split the line by spaces and get the second element
      numberOfPuzzles
    } finally {
      //sourceFile.close()
    }
  }

  def dataParser(): Array[Array[String]] = {
    val source = Source.fromFile(sourceFilePath)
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
      startPoint = startPoint + 1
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


  def parser(): Array[Puzzle] = {

    var array_of_puzzle: Array[Puzzle] = Array()

    for (i <- 0 until getNumberOfPuzzle()) {
      var data = dataParser()
      var (hintRow, hintCol, tmpGrid, size_X, size_Y) = gridIdentifier(data)
      var grid = ConvertGridToNode(tmpGrid)
      var puzzle = PuzzleCreator(size_X, size_Y, grid, hintRow, hintCol)

      array_of_puzzle = array_of_puzzle :+ puzzle
    }
    array_of_puzzle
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
        => " "

        case _ => " "
      }
    }))
  }

  def formatPuzzle(grid_solved: Array[Array[String]], hintRow: Array[Int], hintCol: Array[Int]): Array[Array[String]] = {
    val gridWithHintRow = grid_solved.zip(hintRow).map {case (row, hint) => row :+ hint.toString }
    val puzzle_finished = Array(hintCol.map(_.toString)) ++ gridWithHintRow
    //puzzle_finished.foreach(row => println(row.mkString(" ")))

    puzzle_finished
  }


  def fileWriter(puzzle_solved: Array[Array[String]], size_x: Int, size_y: Int): Unit = {
    val file = File(outputFilePath)
    val writer = new BufferedWriter(new FileWriter(file))

    try{
      writer.write(f"size ${size_x}x${size_y}")
      writer.newLine()

      puzzle_solved.foreach { row =>
        writer.write(row.mkString(" "))
        writer.newLine()
      }
    } finally {
      writer.close()
    }
  }

  def writer(puzzles: Array[Puzzle]): Unit = {
    //val grid_solved = ConvertFinishedGridToTXT(puzzle.Grid)
    //val puzzle_finished = formatPuzzle(grid_solved, puzzle.HintRow, puzzle.HintCol)
    //fileWriter(puzzle_finished, "puzzle_solved.txt")

    val file = new File(outputFilePath)
    val writer = new BufferedWriter(new FileWriter(file))

    try {
      writer.write(f"puzzles ${puzzles.length}")
      writer.newLine()

      for (puzzle <- puzzles) {
        writer.write(f"size ${puzzle.size_X}x${puzzle.size_Y}")
        writer.newLine()

        formatPuzzle(ConvertFinishedGridToTXT(puzzle.Grid), puzzle.HintRow, puzzle.HintCol).foreach { row =>
          writer.write(row.mkString(" "))
          writer.newLine()
        }

        //fileWriter(formatPuzzle(ConvertFinishedGridToTXT(puzzle.Grid), puzzle.HintRow, puzzle.HintCol), puzzle.size_X, puzzle.size_Y)
      }
    } finally {
      writer.close()
      //sourceFile.close()
    }
  }
}