import PuzzleParser.parser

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
  puzzle.linkGrid()
  puzzle.firstRun()


  println("##Starting solver##");
  solverLoop(puzzle)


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

  val (new_puzzle, changed) = puzzle.solveRowCols()
  if (!changed){
    println("solve them nodes")
    val (new_puzzle, changed) = puzzle.solveEachNode()
  }
  new_puzzle.Print()

  if (changed) {
    solverLoop(new_puzzle)
  } else {
    if (new_puzzle.isSolved) {
      println("The puzzle is solved!! Wohoo!")
      return (new_puzzle, true)
    } else {
      println("Sadly it was not solved :|")
      //puzzle.debugPrint()
      (puzzle, false)
    }
  }
}


