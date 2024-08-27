/*
import scala.io.Source



case class Puzzle(size: (Int, Int), grid: Array[Array[String]])

object PuzzleParser {
  def parsePuzzle(lines: Iterator[String]): Puzzle = {
    val sizePattern = """size (\d+)x(\d+)""".r
    var size = (0, 0)
    var grid: Array[Array[String]] = Array.empty

    lines.takeWhile(_.nonEmpty).foreach {
      case sizePattern(rows, cols) =>
        size = (rows.toInt, cols.toInt)
        grid = Array.ofDim[String](size._1, size._2)

      case line if size != (0, 0) =>
        val row = grid.indexWhere(_.forall(_ == null))
        if (row >= 0) {
          grid(row) = line.split(" ").map(_.trim)
        }

      case _ =>

    }

    Puzzle(size, grid)

  }

  def parseFile(filename: String): List[Puzzle] = {
    val lines = Source.fromFile(filename).getLines()
    val puzzles = lines
      .dropWhile(!_.startsWith("puzzles"))
      .drop(1)
      .filterNot(_.startsWith("puzzles"))
      .mkString("\n")
      .split("\nsize")
      .filter(_.nonEmpty)
      .map(p => parsePuzzle(p.split("\n").iterator))
      .toList

    puzzles
  }
}

object PuzzleApp extends App {
  val puzzles = PuzzleParser.parseFile("puzzle_unsolved.txt")
  puzzles.foreach { puzzle =>
    println(s"Puzzle size: ${puzzle.size}")
    puzzle.grid.foreach(row => println(row.mkString(" ")))
    println()
  }
}

*/