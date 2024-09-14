import PuzzleParser.parser

import scala.annotation.tailrec

@main def main(): Unit = {
  println("Hello world!")



  println("Parser:")
  val puzzle: Puzzle = parser()
  println("Parser done:")
/*

  println("Parser printer:")
  puzzle.Print()
  println("Parser Done")


  println("##First run##");
  puzzle.linkGrid()
  puzzle.firstRun()


  println("##Starting solver##");
  solverLoop(puzzle)
 */



  puzzle.linkGrid()
  puzzle.firstRun()

  println("2 nodes")
  println(puzzle.Grid(1)(1))
  println(puzzle.Grid(1)(2))

  puzzle.Grid(1)(2) = puzzle.Grid(1)(2).copy(West = puzzle.Grid(1)(1).East)

  println("Mark east as True")
  puzzle.Grid(1)(1) = puzzle.Grid(1)(1).copy(East = Cardinal.Confirmed)
  println(puzzle.Grid(1)(1))



  println("solve node")
  println(puzzle.Grid(1)(1))
  println(puzzle.Grid(1)(2))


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
      puzzle.debugPrint()
      (puzzle, false)
    }
  }
}


