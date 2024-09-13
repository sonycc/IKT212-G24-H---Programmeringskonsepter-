import PuzzleParser.parser

import scala.annotation.tailrec

@main def main(): Unit = {
  println("Hello world!")


  // Define the Node case class
  val node = new Node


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

}


@tailrec
def solverLoop(puzzle: Puzzle): (Puzzle, Boolean) = {

  println(); println(); println(); println();

  val (new_puzzle, changed) = puzzle.solveRowCols()
  if (!changed){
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
      (puzzle, false)
    }
  }
}


