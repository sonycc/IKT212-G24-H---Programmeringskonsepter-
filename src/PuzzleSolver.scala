
@main def main(): Unit = {
  println("Hello world!")


  // Define the Node case class
  val node = new Node


  // Create a Puzzle instance with dummy data
  val dummyGrid: Array[Array[Node]] = Array(
    Array(node, node),
    Array(node, node)
  )

  val dummyHintRow: Array[Int] = Array(1, 2) // Example hint values for rows
  val dummyHintCol: Array[Int] = Array(3, 4) // Example hint values for columns

  val puzzle = Puzzle(
    size_X = 2,
    size_Y = 2,
    Grid = dummyGrid,
    HintRow = dummyHintRow,
    HintCol = dummyHintCol
  )

  puzzle.Print()

  val newPuzzle = puzzle.updateHints(1,1)

  newPuzzle.Print()

  
  
  /*
  def performSteps(puzzle: Puzzle): (Puzzle, Boolean) = {

    // Fill row with impossible if row/col is full

    for (i <- puzzle.Grid.indices) {
      for (j <- puzzle.Grid(i).indices) {
        // If any of the steps is executed break the loops

        // Direction for an confirmed node is false if the node in that direction is impossible

        // If the node has two directions that is true. It is confirmed
      }
      
      
      if (changesDone) {
        return (new_puzzle, true)
      }
       


    }
  }

  def solveTrainTracks(puzzle: Puzzle): Puzzle = {
    var changesDone = false





    if (!changesDone) {
      val (test_x, test_y) = findNodeToTest()
      val test_node: Node = puzzle.Grid(test_x)(test_y)
      if (test_node.North && puzzle.Grid(test_x-1)(test_y).Status == 0) {
        // If placing the node breaks a rule it won't place the node
        val test_puzzle = solveTrainTracks(puzzle.changeNodeStatus(test_x-1, test_y, 1))

        if (!test_puzzle.doesGridBreakRules()) {
          val tested_puzzle: Puzzle = solveTrainTracks(test_puzzle)

          if (tested_puzzle == test_puzzle) {
            changesDone = false
          }
        } else {
          
        }

      }
    }

    // If puzzle is solved return JUST the puzzle

    solveTrainTracks(new_puzzle)

  }
*/

}

