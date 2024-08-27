
case class Puzzle(size_X: Int, size_Y: Int,
                  Grid: Array[Array[Node]],
                  HintRow: Array[Int],
                  HintCol: Array[Int]) {

  def Print(): Unit = {
    println(s"Size X: $size_X")
    println(s"Size Y: $size_Y")
    println(s"Row Hints Y: ${HintRow.mkString(", ")}")
    println(s"Col hints Y: ${HintCol.mkString(", ")}")

    println("Grid:")
    for(row <- Grid){
      for(node <- row){
        node.Print()
      }
      println()
    }
  }



  // Method to create a new Puzzle with an updated Grid
  def updateGrid(newGrid: Array[Array[Node]]): Puzzle = {
    if (newGrid.length == size_X && newGrid.forall(_.length == size_Y)) {
      new Puzzle(size_X, size_Y, newGrid, HintRow, HintCol)
    }
    else {
      throw new IllegalArgumentException("New grid dimensions must match the puzzle size.")
    }
  }

  // Method to create a new Puzzle with updated HintRow
  def updateHintRow(newHintRow: Array[Int]): Puzzle = {
    if (newHintRow.length == size_Y) {
      new Puzzle(size_X, size_Y, Grid, newHintRow, HintCol)
    } else {
      throw new IllegalArgumentException("New hint row dimensions must match the puzzle size.")
    }
  }

  // Method to create a new Puzzle with updated HintCol
  def updateHintCol(newHintCol: Array[Int]): Puzzle = {
    if (newHintCol.length == size_X) {
      new Puzzle(size_X, size_Y, Grid, HintRow, newHintCol)
    }
     else {
      throw new IllegalArgumentException("New hint column dimensions must match the puzzle size.")
    }
  }

  private def insideBounds(X: Int, Y: Int): Boolean = {
    (0 <= X && X <= size_X && 0 <= Y && Y <= size_Y)
  }

  def updateHints(X: Int, Y: Int): Puzzle = {
    if (insideBounds(X,Y)) {
      val newHintRow = HintRow.clone()
      newHintRow(X) = newHintRow(X)-1
      val newHintCol = HintCol.clone()
      newHintCol(Y) = newHintCol(Y)-1


      new Puzzle(size_X, size_Y, Grid, newHintRow, newHintCol)
    }
      else
      {
        throw new IllegalArgumentException("New hint column dimensions must match the puzzle size.")
      }
    }

  def updateNodeInGrid(X: Int, Y: Int, node: Node): Unit = {
    if (insideBounds(X,Y)) {
      val newGrid = Grid.updated(X, Grid(X).updated(Y, node))
    }
    else{
      throw new IllegalArgumentException("Coordinates out of bounds")
    }
  }






}//puzzle end





