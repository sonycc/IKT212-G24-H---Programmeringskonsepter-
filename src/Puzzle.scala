import scala.util.boundary, boundary.break

case class Puzzle(size_X: Int,
                  size_Y: Int,
                  Grid: Array[Array[Node]],
                  HintRow: Array[Int],
                  HintCol: Array[Int]) {

  def Print(): Unit = {
    println(s"Size X: $size_X")
    println(s"Size Y: $size_Y")
    println(s"Row Hints Y: ${HintRow.mkString(", ")}")
    println(s"Col hints X: ${HintCol.mkString(", ")}")

    println("Grid:")
    for(row <- Grid){
      for(node <- row){
        node.Print()
      }
      println()
    }
  }

  //Link all the nodes directions together
  def linkGrid(): Unit = {
    if(size_X == 1 && size_Y == 1){
      return; //Edge case for 1x1 matrix
    }
    for(X <- 0 until  size_X){
      for(Y <- 0 until  size_Y){
        //Link West
        if (X != 0){
          //Do link
          if(Grid(Y)(X).West == Grid(Y)(X-1).East || Grid(Y)(X-1).East != -1){ //False takes precedence
            Grid(Y)(X) = Grid(Y)(X).copy(West = Grid(Y)(X - 1).East)
          }
          else if(Grid(Y)(X).West != -1){
            Grid(Y)(X-1) = Grid(Y)(X-1).copy(East = Grid(Y)(X).West)
          }
        }

        //Link South
        if (Y != 0){
          //Do link'
          if(Grid(Y)(X).South == Grid(Y-1)(X).North || Grid(Y-1)(X).North != -1) { //False takes precedence
            Grid(Y)(X) = Grid(Y)(X).copy(South = Grid(Y - 1)(X).North)
          }
          else if(Grid(Y)(X).South != -1){
            Grid(Y-1)(X) = Grid(Y-1)(X).copy(North = Grid(Y)(X).South)
          }
        }
      }
    }
    return;
  }

  // Method to check if cooordinates are inside the puzzle grid
  def insideBounds(X: Int, Y: Int): Boolean = {
    (0 <= X && X < size_X && 0 <= Y && Y < size_Y)
  }

  // Method to create a new Puzzle with an updated Grid
  def updateGrid(oldGrid: Array[Array[Node]]): Puzzle = {
    if (oldGrid.length == size_X && oldGrid.forall(_.length == size_Y)) {
      new Puzzle(size_X, size_Y, oldGrid, HintRow, HintCol)
    }
    else {
      throw new IllegalArgumentException("New grid dimensions must match the puzzle size.")
    }
  }

  // Method to create a new Puzzle with updated HintRow
  def updateHintRow(oldHintRow: Array[Int]): Puzzle = {
    if (oldHintRow.length == size_Y) {
      new Puzzle(size_X, size_Y, Grid, oldHintRow, HintCol)
    } else {
      throw new IllegalArgumentException("New hint row dimensions must match the puzzle size.")
    }
  }

  // Method to create a new Puzzle with updated HintCol
  def updateHintCol(oldHintCol: Array[Int]): Puzzle = {
    if (oldHintCol.length == size_X) {
      new Puzzle(size_X, size_Y, Grid, HintRow, oldHintCol)
    }
     else {
      throw new IllegalArgumentException("New hint column dimensions must match the puzzle size.")
    }
  }

  //Method to update the Col&Row hints
  def updateHints(X: Int, Y: Int): Puzzle = {
    if (insideBounds(X,Y)) {
       return copy(
        HintRow = HintRow.slice(0,X) ++ Array(HintRow(X)-1) ++ HintRow.slice(X+1,size_X),
        HintCol = HintCol.slice(0,Y) ++ Array(HintCol(Y)-1) ++ HintCol.slice(Y+1,size_Y))
    }
    else
    {
      throw new IllegalArgumentException("New hint column dimensions must match the puzzle size.")
    }
  }

  def updateNodeInGrid(x: Int, y: Int, node: Node): Array[Array[Node]] = {
    if (insideBounds(x, y)) {
      Grid.slice(0, x) ++ Array(Grid(x).slice(0, y) ++ Array(node) ++ Grid(x).drop(y+1)) ++ Grid.drop(x+1)
    }
    else{
      throw new IllegalArgumentException("Coordinates out of bounds")
    }
  }

  def getRow(Y: Int): Array[Node] = {
    Grid(Y);
  }

  def getCol(X: Int): Array[Node] = {
    val newArray: Array[Node] = new Array[Node](size_Y);
    for (i <- Grid.indices) {
      newArray(i) = Grid(i)(X)
    }
    newArray;
  }

  def getNode(X: Int, Y: Int): Node = {
    Grid(Y)(X)
  }

  //Function that does a lot of preliminary work
  def firstRun(): Unit = {

      for (row <- Grid.indices) { // Loop over row indices
        if (HintRow(row) == 0){
          Grid(row).foreach( node => node.markImpossible())
        }
        else if(HintRow(row) == size_X ){
          Grid(row).foreach( node => node.markPossible())
        }
        else{
          //do nothing
        }

        for (col <- Grid(row).indices) { // Loop over column indice for each row indice

          /* Redundant
          //check for hint == 0//MAX
          if (HintRow(row) == 0 || HintCol(col) == 0){
            Grid(row)(col) = Grid(row)(col).markImpossible()
          }
          else if (HintRow(row) == size_Y || HintCol(col) == size_X){
            Grid(row)(col) = Grid(row)(col).markPossible()
          }
          else{
            //do nohting
          }
*/
          // Mark edges as impossible
          if (row == 0){
            if (Grid(row)(col).North == 0){
              Grid(row)(col) = Grid(row)(col).copy(North = -1)
            }
          }
          else if (row == size_Y){
            if (Grid(row)(col).South == 0){
              Grid(row)(col) = Grid(row)(col).copy(South = -1)
            }
          }
          else{
            //do nothing
          }

          if (col == 0){
            if (Grid(row)(col).West == 0){
              Grid(row)(col) = Grid(row)(col).copy(West = -1)
            }
          }
          else if (col == size_X){
            if(Grid(row)(col).East == 0){
              Grid(row)(col) = Grid(row)(col).copy(East = -1)
            }
          }
          else{
            //do nothing
          }

          /* redundant
          //set all confirmed nodes leading and trailling nodes to possible
          if(Grid(row)(col).Status == 3){
            Grid(row)(col).Direction match {
              case 1 => { //1- vertical
                if (row != 0) {
                  Grid(row-1)(col) = Grid(row-1)(col).copy(Status = 1)
                }
                if (row != size_Y) {
                  Grid(row+1)(col) = Grid(row+1)(col).copy(Status = 1)
                }

              }
              case 2 => { //2- Horizontal
                if (col != 0){
                  Grid(row)(col-1) = Grid(row)(col-1).copy(Status = 1)
                }
                if (col != size_X){
                  Grid(row)(col+1) = Grid(row)(col+1).copy(Status = 1)
                }
              }
              case 3 => { //3- NW
                if(row != 0){
                  Grid(row-1)(col) = Grid(row-1)(col).copy(Status = 1)
                }
                if(col != 0){
                  Grid(row)(col-1) = Grid(row)(col-1).copy(Status = 1)
                }
              }
              case 4 => { //4- NE
                if(row != 0){
                  Grid(row-1)(col) = Grid(row-1)(col).copy(Status = 1)
                }
                if(col != size_X){
                  Grid(row)(col+1) = Grid(row)(col+1).copy(Status = 1)
                }
              }
              case 5 => { //5- SW
                if(row != size_Y){
                  Grid(row+1)(col) = Grid(row+1)(col).copy(Status = 1)
                }
                if(col != 0){
                  Grid(row)(col-1) = Grid(row)(col-1).copy(Status = 1)
                }
              }
              case 6 => {//6- SE
                if (row != size_Y) {
                  Grid(row+1)(col) = Grid(row+1)(col).copy(Status = 1)
                }
                if (col != size_X) {
                  Grid(row)(col+1) = Grid(row)(col+1).copy(Status = 1)
                }
              }
              case _ => throw Exception("Node status was 'SET' but no direction found")
            }
          }
          */
        }
      }
    }




  def solveEachNode(): (Puzzle, Boolean) = {
    //Returns true if something changed
    // Map over the Grid and run solve on every Node
    val (newGrid, accumulatedBool) = Grid.map(row => row.map { node =>
      val (newNode, boolResult, _) = node.solve() // Node.solve returns (Node, Boolean, Byte), ignore the Byte
      (newNode, boolResult) // Return a tuple of the new Node and the Boolean result
    }).map(_.unzip).unzip // Unzip into two arrays: new Nodes and Boolean flags

    // Combine all Boolean results with logical OR
    val finalBool = accumulatedBool.flatten.reduce(_ || _)

    // Return a new instance of Puzzle with the updated Grid and the combined Boolean result
    (this.copy(Grid = newGrid), finalBool)
  }


  def nodeSum(nodes: Array[Node]): Int = {
    nodes.count(node => node.Status == 1 || node.Status == 3)
  }

  def nodeNOTSum(nodes: Array[Node]): Int = {
    nodes.count(node => node.Status == 2)
  }

  //Checks if a row can be completed with the given nodes
  def solveRows(): Unit = {
    for (row <- 0 until this.size_Y){
      if(nodeSum(getRow(row)) == HintRow(row)){
        //Mark all status == 0 -> Status = 2
        Grid(row).indices.foreach { i =>
          if (Grid(row)(i).Status == 0) {
            Grid(row)(i) = Grid(row)(i).markImpossible()
          }
        }
      }
      else if(nodeNOTSum(getRow(row)) == (size_Y-HintRow(row))){
        //Mark all status == 0 -> Status = 1
        Grid(row).indices.foreach { i =>
          if (Grid(row)(i).Status == 0) {
            Grid(row)(i) = Grid(row)(i).markPossible()
          }
        }
      }
    }
  }

  def solveCols(): Unit = {
    for (col <- 0 until this.size_X){
      if(nodeSum(getCol(col)) == HintCol(col)){
        //Mark all status == 0 -> Status = 2
        for( row <- 0 until this.size_Y ){
          if(Grid(row)(col).Status == 0){
            Grid(row)(col) = Grid(row)(col).markImpossible()
          }
        }
      }
      else if(nodeNOTSum(getCol(col)) == (size_X-HintCol(col))){
        //Mark all status == 0 -> Status = 1
        for (row <- 0 until this.size_Y) {
          if (Grid(row)(col).Status == 0) {
            Grid(row)(col) = Grid(row)(col).markPossible()
          }
        }
      }
    }
  }


  def solverRowCols(): (Puzzle, Boolean) = {
    //Do the code that takes the solved rows and cols and returns a new puzzle
    //return true if something changed

    (this, false)
  }


  def changeNodeStatus(x: Int, y: Int, new_status: Int): Puzzle = {
    if (HintRow(x) > 0 && HintCol(y) > 0) {
      val new_node = Grid(x)(y).copy(Status = new_status)
      val new_puzzle = updateHints(x, y)

      new_puzzle.copy(Grid = updateNodeInGrid(x, y, new_node))
    } else {
      throw IllegalArgumentException("The row or column is already full. This should not be legal")
    }
  }

  /*
  def doesGridBreakRules(): Boolean = {
    for (i <- HintCol) {
      if (i < 0) {
        return true
      }
    }

    for (j <- HintRow) {
      if (j < 0) {
        return true
      }
    }
    false
  }

   */

  /*
  def getOneNeighbour(x: Int, y: Int): (Int, Int) = {
    if (Grid(x)(y).North && Grid(x-1)(y).Status == 0) {
      (x-1, y)
    } else if (Grid(x)(y).East && Grid(x)(y+1).Status == 0) {
      (x, y+1)
    } else if (Grid(x)(y).South && Grid(x+1)(y).Status == 0) {
      (x+1, y)
    } else if (Grid(x)(y).West && Grid(x)(y-1).Status == 0) {
      (x, y-1)
    } else {
      (-1, -1)
    }
  }
   */

  def isSolved: Boolean = {

    //Check at all RowHints and ColHints are satisfied
    boundary {
      for (i_col <- 0 until this.size_X) {
        if (nodeSum(getCol(i_col)) != this.HintCol(i_col)) {
          boundary.break(false)
        }
      }
      for (i_row <- 0 until this.size_Y) {
        if (nodeSum(getCol(i_row)) != this.HintCol(i_row)) {
          boundary.break(false)
        }
      }
    }

    //Check if any node is not set
    Grid.forall(_.forall(_.isUnSet()))
  }

  def invalidateFilledRows(rows: Array[Node], hintRows: Int): Array[Node] = {
    //if (nodeSum(nodes)){}
    if (nodeSum(rows) == hintRows) {
    rows.map { node =>
        if (node.Status == 0) node.copy(Status = 2) else node
      }
    } else rows
  }

  /*
  def invalidateFilledColoumns(grid: Array[Array[Node]], hintCol: Array[Int]): Array[Array[Node]] = {
    val transposed = grid.transpose // Transpose the grid to treat columns as rows
    val updatedTransposed = transposed.zip(hintCol).map { case (col, hint) =>
      updateRowIfHintMatches(col, hint) // Use the row logic to update columns
    }
    updatedTransposed.transpose // Transpose back to the original grid format
  }
  
  def updateRowsAndColumns(puzzle: Puzzle): Puzzle = {
  val puzzleWithUpdatedRows = processRows(puzzle) // First update rows
  val fullyUpdatedPuzzle = processColumns(puzzleWithUpdatedRows) // Then update columns
  fullyUpdatedPuzzle
}
*/

}//puzzle end





