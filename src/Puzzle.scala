
case class Puzzle(size_X: Int,
                  size_Y: Int,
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

  def linkGrid(): Unit = {
    if(size_X == 1 && size_Y == 1){
      return; //Edge case for 1x1 matrix
    }
    for(X <- 0 until  size_X){
      for(Y <- 0 until  size_Y){
        //Link West
        if (X != 0){
          //Do link
          if(Grid(Y)(X).West == Grid(Y)(X-1).East || !Grid(Y)(X-1).East){ //False takes precedence
            Grid(Y)(X) = Grid(Y)(X).copy(West = Grid(Y)(X - 1).East)
          }
          else if(!Grid(Y)(X).West){
            Grid(Y)(X-1) = Grid(Y)(X-1).copy(East = Grid(Y)(X).West)
          }
        }

        //Link South
        if (Y != 0){
          //Do link'
          if(Grid(Y)(X).South == Grid(Y-1)(X).North || !Grid(Y-1)(X).North) { //False takes precedence
            Grid(Y)(X) = Grid(Y)(X).copy(South = Grid(Y - 1)(X).North)
          }
          else if(!Grid(Y)(X).South){
            Grid(Y-1)(X) = Grid(Y-1)(X).copy(North = Grid(Y)(X).South)
          }
        }
      }
    }
    return;
  }

  // Method to check if cooordinates are inside the puzzle grid
  private def insideBounds(X: Int, Y: Int): Boolean = {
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
       return new Puzzle(size_X,
        size_Y,
        Grid,
        HintRow.slice(0,X) ++ Array(HintRow(X)-1) ++ HintRow.slice(X+1,size_X),
        HintCol.slice(0,Y) ++ Array(HintCol(Y)-1) ++ HintCol.slice(Y+1,size_Y))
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

  def getRow(Y: Int): Array[Node] = {
    Grid(Y);
  }
  /*
  def getRowCount(Y: Int): Int = {
    Grid(Y) // for each Node in Grid: Array[Node]. Sum the ammount of Nodes with Status == 1 or Status == 4
  }  
   */


  def getCol(X: Int): Array[Node] = {
    val newArray: Array[Node] = new Array[Node](size_X);
    for (i <- Grid.indices) {
      newArray(i) = Grid(i)(X)
    }
    newArray;
  }
  
  /*
  def getRowCount(X: Int): Int = {
    
  }
   */
  
  def getNode(X: Int, Y: Int): Node = {
    Grid(Y)(X)
  }

  def firstRun(): Unit = {
      for (row <- Grid.indices) { // Loop over row indices
        if (HintRow(row) == 0){
          println("Mark all as impossible");
        }
        else if(HintRow(row) == size_X ){
          println("Mark all as possible")
        }
        //check for hint == 0//MAX
        for (col <- Grid(row).indices) { // Loop over column indices for each row
          //check for hint == 0//MAX
          val node = Grid(row)(col) // Access the element in the grid
          //set all edge nodes edges to impossible
          //set all confirmed nodes leading and trailling nodes to possible

        }
      }
    }

  def solveLoop(): Unit = {
    val solved:Boolean = false;
    while(!solved){
      for (i <- Grid.indices) { // Loop over row indices
        //check for hint == 0
        for (j <- Grid(i).indices) { // Loop over column indices for each row
          //check for hint == 0
          val node = Grid(i)(j) // Access the element in the grid
          //Solve node if possible

        }
      }
    }
  }


  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  


  def changeNodeStatus(x: Int, y: Int, new_status: Int): Puzzle = {
    val old_node: Node = Grid(x)(y)
    val new_node = old_node.copy(Status = new_status)
    
    val new_puzzle = updateHints(x, y)
    
    //val new_grid: Puzzle = Grid(x).update(y, new_node)
    //Trenger ny grid, du gir den puzzle
    
    val new_grid: Array[Array[Node]] = this.Grid //Midlertidig for å forhindre krasj
    Puzzle(new_puzzle.size_X, new_puzzle.size_Y, new_grid, new_puzzle.HintRow, new_puzzle.HintCol)
  }
  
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


}//puzzle end





