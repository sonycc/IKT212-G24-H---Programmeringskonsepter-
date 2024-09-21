import PuzzleParser.{parser, writer}

import scala.annotation.tailrec

@main def main(): Unit = {
  println("Hello world!")



  println("Parser:")
  val puzzle: Puzzle = parser()
  println("Parser done:")

  //puzzle.Grid(36)(1).debugPrint()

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


  //puzzle_to_print.Grid(36)(1).debugPrint() //why does north get set to empty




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


  val (rowcol_puzzle, changed_1) = puzzle.solveRowCols()
  val (node_puzzle, changed_2) = rowcol_puzzle.solveEachNode()
  val (changed_3) = node_puzzle.loopFinder()
  node_puzzle.findAndEnclose()

  node_puzzle.Print()



  if (changed_1 || changed_2) {
    solverLoop(node_puzzle)
  } else {
    if (node_puzzle.isSolved) {
      println("The puzzle is solved!! Wohoo!")
      return (node_puzzle, true)
    } else {
      println("Sadly it was not solved :|")
      //puzzle.debugPrint()
      writer(puzzle)
      (puzzle, false)
    }
  }
}


