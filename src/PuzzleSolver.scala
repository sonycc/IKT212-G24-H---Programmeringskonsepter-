import PuzzleParser.{parser, writer}

import scala.annotation.tailrec

@main def main(): Unit = {
  println("Hello world!")



  println("Parser:")
  val puzzle: Puzzle = parser()
  println("Parser done:")


  println("Parser printer:")
  puzzle.Print()
  println("Parser Done")


  println("##First run##");

  puzzle.firstRun()
  puzzle.linkGrid()



  println("##Starting solver##");
  val (puzzle_to_print, _) = solverLoop(puzzle)






  /*

    var (puzzle_1, changed) = puzzle.solveRowCols()
    puzzle_1.Print()


    var (puzzle_2, _) = puzzle_1.solveRowCols()

    var (puzzle_3, _) = puzzle_2.solveRowCols()
    puzzle_3.Print()

    var (puzzle_4, _) = puzzle_3.solveRowCols()
    puzzle_4.Print()

    var (puzzle_5, _) = puzzle_4.solveEachNode()
    puzzle_5.Print()

   */


}


@tailrec
def solverLoop(puzzle: Puzzle): (Puzzle, Boolean) = {

  println(); println(); println(); println();


  val (temp_puzzle, changed_1) = puzzle.solveRowCols()
  val (new_puzzle, changed_2) = temp_puzzle.solveEachNode()

  new_puzzle.Print()



  if (changed_1 || changed_2) {
    solverLoop(new_puzzle)
  } else {
    if (new_puzzle.isSolved) {
      println("The puzzle is solved!! Wohoo!")
      return (new_puzzle, true)
    } else {
      println("Node at (3, 1):")
      println(f"North: ${new_puzzle.Grid(3)(1).North}")
      println(f"East: ${new_puzzle.Grid(3)(1).East}")
      println(f"South: ${new_puzzle.Grid(3)(1).South}")
      println(f"West: ${new_puzzle.Grid(3)(1).West}")
      println("Sadly it was not solved :|")
      //puzzle.debugPrint()
      writer(puzzle)
      (puzzle, false)
    }
  }
}


