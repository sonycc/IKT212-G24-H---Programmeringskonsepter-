
@main
def main(): Unit = {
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


}

