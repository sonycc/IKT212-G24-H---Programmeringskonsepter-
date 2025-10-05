import scala.util.boundary, boundary.break

def findNodeToTest(puzzle: Puzzle): Array[Int] = {

  boundary {
    for (i <- puzzle.Grid.indices) {
      for (j <- puzzle.Grid(i).indices) {
        if (puzzle.Grid(i)(j).threeWays()) {
          break(Array(i, j))
        }
      }
    }
  }

  println("Could not find a node to test")
  Array(-1, -1)
}

/*
def gambler(puzzle: Puzzle): (Puzzle, Boolean) = {
  val coordinates: Array[Int] = findNodeToTest(puzzle)

  if (coordinates.contains(-1)) {
    return (puzzle, false)
  }

  val (test_x1, test_y1) = puzzle.getOneNeighbour(coordinates(0), coordinates(1))

  if (puzzle.insideBounds(test_x1, test_y1)) {
    val puzzle1: Puzzle = puzzle.changeNodeStatus(test_x1, test_y1, 1)

    // perform steps with puzzle1

    // If it was not able to solve this, keep on going with the next neighbour
    // Set the direction

  }


  (puzzle, false)
}

 */