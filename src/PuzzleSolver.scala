
import scala.annotation.tailrec

@main def PuzzleSolver(inFile: String = "puzzle_unsolved.txt" , outFile: String = "puzzle_solved.txt"): Unit = {


  PuzzleReaderWriter.initReaderWriter(inFile, outFile)

  println("Hello world!")



  println("Parser:")
  val puzzles: Array[Puzzle] = PuzzleReaderWriter.parser()
  //val puzzles: Array[Puzzle] = AlternativeReaderWriter.readFromFile(inFile)
  //PuzzleReaderWriter.closeInput()
  println("Parser done:")
  println(f"Length of puzzles: ${puzzles.length}")

  val solvedPuzzles: Array[Puzzle] = puzzles.map { puzzle =>
    puzzle.linkGrid()
    puzzle.firstRun()

    val (puzzle_Out, _) = solverLoop(puzzle)

    puzzle_Out
  }

  PuzzleReaderWriter.writer(solvedPuzzles)
  //AlternativeReaderWriter.writeToFile(outFile, solvedPuzzles)
  //PuzzleReaderWriter.closeOutput()
}



@tailrec
def solverLoop(puzzle: Puzzle): (Puzzle, Boolean) = {

  println(); println(); println(); println();



  val (rowcol_puzzle, changed_1) = puzzle.solveRowCols()
  val (node_puzzle, changed_2) = rowcol_puzzle.solveEachNode()
  val (changed_3) = node_puzzle.loopFinder()
  val (changed_4) = node_puzzle.markOutSingles()
  if (changed_1 || changed_2 || changed_3 || changed_4) {
    node_puzzle.findAndEnclose()
  }



  //node_puzzle.Print()



  if (changed_1 || changed_2 || changed_3 || changed_4) {
    solverLoop(node_puzzle)
  } else {
    if (node_puzzle.isSolved) {
      println("The puzzle is solved!! Wohoo!")
      return (node_puzzle, true)
    } else {
      println("Sadly it was not solved :|")
      puzzle.Print()
      (puzzle, false)
    }
  }
}


