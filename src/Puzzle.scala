import scala.util.boundary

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
          if(Grid(Y)(X).West == Grid(Y)(X-1).East || Grid(Y)(X-1).East != Cardinal.Impossible){ //False takes precedence
            Grid(Y)(X) = Grid(Y)(X).copy(West = Grid(Y)(X - 1).East)
          }
          else if(Grid(Y)(X).West != Cardinal.Impossible){
            Grid(Y)(X-1) = Grid(Y)(X-1).copy(East = Grid(Y)(X).West)
          }
        }

        //Link South
        if (Y != 0){
          //Do link'
          if(Grid(Y)(X).South == Grid(Y-1)(X).North || Grid(Y-1)(X).North != Cardinal.Impossible) { //False takes precedence
            Grid(Y)(X) = Grid(Y)(X).copy(South = Grid(Y - 1)(X).North)
          }
          else if(Grid(Y)(X).South != Cardinal.Impossible){
            Grid(Y-1)(X) = Grid(Y-1)(X).copy(North = Grid(Y)(X).South)
          }
        }
      }
    }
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
        println("found empty row")
        Grid(row).foreach( node => node.markImpossible())
      }
      else if(HintRow(row) == size_X ){
        println("Found full row")
        Grid(row).foreach( node => node.markPossible())
      }
      else{
        //do nothing
      }

      for (col <- Grid(row).indices) { // Loop over column indice for each row indice

        // Mark edges as impossible
        if (row == 0){
          if (Grid(row)(col).North == Cardinal.Empty){
            Grid(row)(col) = Grid(row)(col).copy(North = Cardinal.Impossible)
          }
        }
        else if (row == size_Y-1){
          if (Grid(row)(col).South == Cardinal.Empty){
            Grid(row)(col) = Grid(row)(col).copy(South = Cardinal.Impossible)
          }
        }
        else{
          //not an edge
        }

        if (col == 0){
          if (Grid(row)(col).West == Cardinal.Empty){
            Grid(row)(col) = Grid(row)(col).copy(West = Cardinal.Impossible)
          }
        }
        else if (col == size_X-1){
          if(Grid(row)(col).East == Cardinal.Empty){
            Grid(row)(col) = Grid(row)(col).copy(East = Cardinal.Impossible)
          }
        }
        else{
          //not an edge
        }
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
    nodes.count(node => node.Status == NodeStatus.Confirmed || node.Status == NodeStatus.Set)
  }

  def nodeNOTSum(nodes: Array[Node]): Int = {
    nodes.count(node => node.Status == NodeStatus.Impossible)
  }

  //Checks if a row can be completed with the given nodes
  def solveRows(): Unit = {
    for (row <- 0 until this.size_Y){
      if(nodeSum(getRow(row)) == HintRow(row)){
        //Mark all status == 0 -> Status = 2
        Grid(row).indices.foreach { i =>
          if (Grid(row)(i).Status == NodeStatus.Empty) {
            Grid(row)(i) = Grid(row)(i).markImpossible()
          }
        }
      }
      else if(nodeNOTSum(getRow(row)) == (size_Y-HintRow(row))){
        //Mark all status == 0 -> Status = 1
        Grid(row).indices.foreach { i =>
          if (Grid(row)(i).Status == NodeStatus.Empty) {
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
          if(Grid(row)(col).Status == NodeStatus.Empty){
            Grid(row)(col) = Grid(row)(col).markImpossible()
          }
        }
      }
      else if(nodeNOTSum(getCol(col)) == (size_X-HintCol(col))){
        //Mark all status == 0 -> Status = 1
        for (row <- 0 until this.size_Y) {
          if (Grid(row)(col).Status == NodeStatus.Empty) {
            Grid(row)(col) = Grid(row)(col).markPossible()
          }
        }
      }
    }
  }


/*
  def solveRowCols(): (Puzzle, Boolean) = {
    //Do the code that takes the solved rows and cols and returns a new puzzle
    //return true if something changed

    var returnbool :Boolean = false

    return (this.copy(Grid =
      Grid.zipWithIndex.map{ case (row, rowIndex) =>
        row.zipWithIndex.map { case (node, colIndex) =>
          //  check if row is completed                                     Check if node empty
          if( (nodeSum(getRow(row)) == HintRow(row)) &&                     (node.Status == NodeStatus.Empty)){
            node.markImpossible()
            returnbool = true
          }
          //        check if row is empty                                   Check if node empty
          else if(  (nodeNOTSum(getRow(row)) == (size_Y-HintRow(row))) &&   (node.Status == NodeStatus.Empty)){
            node.markPossible()
            returnbool = true
          }
          //        check if col is completed                               Check if node empty
          else if(  (nodeSum(getCol(col)) == HintCol(col)) &&               (node.Status == NodeStatus.Empty)){
            node.markImpossible()
            returnbool = true
          }
          //        check if col is empty                                   Check if node empty
          else if(  (nodeNOTSum(getCol(col)) == (size_X-HintCol(col))) &&   (node.Status == NodeStatus.Empty)){
            node.markPossible()
            returnbool = true
          }
          else{
            node
          }
        }
      },
      returnbool
    )
  }
 */


  def solveRowCols(): (Puzzle, Boolean) = {


    // Helper func that handles each node based on its row and col index
    def processNode(node: Node, row: Int, col: Int): (Node, Boolean) = {
      if (node.Status == NodeStatus.Empty) {
        val rowSum = nodeSum(getRow(row))
        val colSum = nodeSum(getCol(col))
        val rowHint = HintRow(row)
        val colHint = HintCol(col)

        val updatedNode = if (rowSum == rowHint || colSum == colHint) {
          node.markImpossible()
        } else if (nodeNOTSum(getRow(row)) == (size_Y - rowHint) || nodeNOTSum(getCol(col)) == (size_X - colHint)) {
          node.markPossible()
        } else {
          node
        }

        (updatedNode, updatedNode != node)
      } else {
        (node, false)
      }
    }

    // Transform the Grid and track if any nodes were updated
    val (updatedGrid, anyChanged) = Grid.zipWithIndex.foldLeft((Array.ofDim[Node](Grid.length, Grid.head.length), false)) {
      case ((accGrid, changed), (rowArray, rowIndex)) =>
        val (updatedRowArray, rowChanged) = rowArray.zipWithIndex.foldLeft((Array.ofDim[Node](rowArray.length), changed)) {
          case ((accRow, rowChanged), (node, colIndex)) =>
            val (updatedNode, nodeChanged) = processNode(node, rowIndex, colIndex)
            (accRow :+ updatedNode, rowChanged || nodeChanged)
        }
        accGrid(rowIndex) = updatedRowArray
        (accGrid, rowChanged)
    }

    // Return the updated Puzzle and  cahngeFlag
    (this.copy(Grid = updatedGrid), anyChanged)
  }


  def changeNodeStatus(x: Int, y: Int, new_status: NodeStatus): Puzzle = {
    if (HintRow(x) > 0 && HintCol(y) > 0) {
      val new_node = Grid(x)(y).copy(Status = new_status)
      val new_puzzle = updateHints(x, y)

      new_puzzle.copy(Grid = updateNodeInGrid(x, y, new_node))
    } else {
      throw IllegalArgumentException("The row or column is already full. This should not be legal")
    }
  }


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
        if (node.Status == NodeStatus.Empty) node.copy(Status = NodeStatus.Set) else node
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





