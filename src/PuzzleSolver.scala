import PuzzleParser.{parser, writer}

import scala.annotation.tailrec

@main def main(): Unit = {
  println("Hello world!")



  println("Parser:")
  val puzzle: Puzzle = parser()
  println("Parser done:")


  puzzle.linkGrid()



  println("Parser printer:")
  puzzle.Print()
  println("Parser Done")


  println("##First run##");
  puzzle.firstRun()


  puzzle.Print()



  println("##Starting solver##");
  val (puzzle_to_print, _) = solverLoop(puzzle)


  puzzle_to_print.Print()
  val (newPuzzle, _) = puzzle_to_print.markOutSingles()
  println("singles test")
  newPuzzle.Print()


}


@tailrec
def solverLoop(puzzle: Puzzle): (Puzzle, Boolean) = {

  println(); println(); println(); println();



  val (rowcol_puzzle, changed_1) = puzzle.solveRowCols()
  val (node_puzzle, changed_2) = rowcol_puzzle.solveEachNode()
  val (changed_3) = node_puzzle.loopFinder()
  node_puzzle.findAndEnclose()


  node_puzzle.Print()



  if (changed_1 || changed_2 || changed_3) {
    solverLoop(node_puzzle)
  } else {
    if (node_puzzle.isSolved) {
      println("The puzzle is solved!! Wohoo!")
      writer(puzzle)
      return (node_puzzle, true)
    } else {
      println("Sadly it was not solved :|")
      //puzzle.debugPrint()
      writer(puzzle)
      (puzzle, false)
    }
  }
}


