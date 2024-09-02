

def findNodeToTest(puzzle: Puzzle): (Int, Int) = {
  for (i <- puzzle.Grid.indices) {
    for (j <- puzzle.Grid(i).indices) {
      if (puzzle.Grid(i)(j).threeWays()) {
        (i, j)
      }
    }
  }
  throw IllegalStateException("Did not find a node to test")
}