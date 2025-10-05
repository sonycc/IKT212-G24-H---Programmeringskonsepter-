
import NodeStatus.Impossible

import scala.util.control.Breaks.*
import scala.annotation.tailrec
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
    for(row <- this.Grid){
      for(node <- row){
        if (node == null) {
          println("null Node found")
        }
        else{
          node.Print()
          print(" ")
        }
      }
      println()
    }
  }

  def debugPrint(): Unit = {
    println(s"Size X: $size_X")
    println(s"Size Y: $size_Y")
    println(s"Row Hints Y: ${HintRow.mkString(", ")}")
    println(s"Col hints X: ${HintCol.mkString(", ")}")

    println("Grid:")
    for (row <- this.Grid) {
      for (node <- row) {
        if (node == null) {
          println("null Node found")
        }
        else {
          node.debugPrint()
        }
      }
      println()
    }
  }


  //Link all the nodes directions together
  def linkGrid(): Unit = {
    if(size_X == 1 && size_Y == 1){
      return; //Edge case for 1x1 matrix
    }
    for(Y <- 0 until  size_Y){
      for(X <- 0 until  size_X){

        //println(s"linking $X, $Y")
        //Link West
        if (X != 0){
          //Do link
          if(Grid(Y)(X).West.State == Grid(Y)(X-1).East.State || Grid(Y)(X-1).East.State != CardinalStatus.Empty){ //False takes precedence
            Grid(Y)(X) = Grid(Y)(X).copy(West = Grid(Y)(X - 1).East)
            //println(s"West link in $X, $Y ")
          }
          else {
            Grid(Y)(X-1) = Grid(Y)(X-1).copy(East = Grid(Y)(X).West)
            //println(s"East link in $X, $Y ")
          }

        }

        //Link South
        if (Y != 0){
          //Do link
          if(Grid(Y)(X).North.State == Grid(Y-1)(X).South.State || Grid(Y-1)(X).South.State != CardinalStatus.Empty) { //False takes precedence
            Grid(Y)(X) = Grid(Y)(X).copy(North = Grid(Y - 1)(X).South)
            //println(s"South link in $X, $Y ")
          }
          else {
            Grid(Y-1)(X) = Grid(Y-1)(X).copy(South = Grid(Y)(X).North)
            //println(s"North link in $X, $Y ")
          }
        }
      }
    }
  }

  //Debug printer for checking link problems
  def checklinkGrid(): Unit = {
    if (size_X == 1 && size_Y == 1) {
      return; //Edge case for 1x1 matrix
    }
    for (Y <- 0 until size_Y) {
      for (X <- 0 until size_X) {
        //println(s"Cheking $X, $Y")
        //Link West
        if (X != 0) {
          //Do link
          if (Grid(Y)(X).West.hashCode() == Grid(Y)(X - 1).East.hashCode()) { //False takes precedence
            //println(s"West link in $X, $Y ")
          }
        }
        if (X != size_X) {
          //Do link
          if (Grid(Y)(X).East.hashCode() == Grid(Y)(X + 1).West.hashCode()) { //False takes precedence
            //println(s"West link in $X, $Y ")
          }
        }
        if (Y != 0) {
          //Do link
          if (Grid(Y)(X).North.hashCode() == Grid(Y)(X - 1).South.hashCode()) { //False takes precedence
            //println(s"West link in $X, $Y ")
          }
        }
        if (Y != size_Y) {
          //Do link
          if (Grid(Y)(X).South.hashCode() == Grid(Y)(X + 1).North.hashCode()) { //False takes precedence
            //println(s"West link in $X, $Y ")
          }
        }

      }
    }
  }

  // Method to check if cooordinates are inside the puzzle grid
  def insideBounds(X: Int, Y: Int): Boolean = {
    (0 <= X && X < size_X && 0 <= Y && Y < size_Y)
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


  //Function that Trims all edges
  def firstRun(): (Puzzle) = {
    val (newGrid) = Grid.zipWithIndex.map { case (row, rowIndex) =>
      row.zipWithIndex.map { case (node, colIndex) =>
        // Check if the node is on the edge
        if (rowIndex == 0 && node.North.State != CardinalStatus.Confirmed) { //TOP
            node.North.State = CardinalStatus.Impossible
        }
        if (rowIndex == size_Y-1 && node.South.State != CardinalStatus.Confirmed){ //BOT
          node.South.State = CardinalStatus.Impossible
        }
        if (colIndex == 0 && node.West.State != CardinalStatus.Confirmed ) { //LEFT
          node.West.State = CardinalStatus.Impossible
        }
        if (colIndex == size_X-1 && node.East.State != CardinalStatus.Confirmed){ //RIGHT
          node.East.State = CardinalStatus.Impossible
        }

        val newNode = node.copy()
        newNode
      }
    }

    this.copy(Grid = newGrid) // return puzzle with new grid
  }


  def solveEachNode(): (Puzzle, Boolean) = {
    //Returns true if something changed
    // Map over the Grid and run solve on every Node
    val (new_Grid, accumulatedBool) = Grid.map(row => row.map { node =>
      val (newNode, boolResult, _) = node.solve() // Node.solve returns (Node, Boolean, Byte), ignore the Byte
      (newNode, boolResult) // Return a tuple of the new Node and the Boolean result
    }).map(_.unzip).unzip // Unzip into two arrays: new Nodes and Boolean flags

    // Combine all Boolean results with logical OR
    val returnbool = accumulatedBool.flatten.reduce(_ || _)
    //println("finalbool")
    //println(finalBool)

    // Return a new instance of Puzzle with the updated Grid and the combined Boolean result
    if (returnbool) {
      val (new_Puzzle, _) = this.copy(Grid = new_Grid).solveRowCols()
      return (new_Puzzle, returnbool)
    }
    else {
      (this.copy(), returnbool)
    }
  }


  def nodeSum(nodes: Array[Node]): Int = {
    nodes.count(node => node.Status == NodeStatus.Confirmed || node.Status == NodeStatus.Set)
  }

  def nodeNOTSum(nodes: Array[Node]): Int = {
    nodes.count(node => node.Status == NodeStatus.Impossible)
  }

  def solveRowCols(): (Puzzle, Boolean) = {


    //Do the code that takes the solved rows and cols and returns a new puzzle
    //return true if something changed

    var returnbool :Boolean = false


    val new_Grid = Grid.zipWithIndex.map{ case (row, rowIndex) =>
      row.zipWithIndex.map { case (node, colIndex) =>

        //  check if row is completed                                     Check if node empty
        if ((nodeSum(getRow(rowIndex)) == HintRow(rowIndex)) && (node.Status == NodeStatus.Empty)) {
          returnbool = true
          node.markImpossible()
        }
        //        check if row is empty                                   Check if node empty
        else if ((nodeNOTSum(getRow(rowIndex)) == (size_X - HintRow(rowIndex))) && (node.Status == NodeStatus.Empty)) {
          returnbool = true
          node.markPossible()
        }
        //        check if col is completed                               Check if node empty
        else if ((nodeSum(getCol(colIndex)) == HintCol(colIndex)) && (node.Status == NodeStatus.Empty)) {
          returnbool = true
          node.markImpossible()
        }
        //        check if col is empty                                   Check if node empty
        else if ((nodeNOTSum(getCol(colIndex)) == (size_Y - HintCol(colIndex))) && (node.Status == NodeStatus.Empty)) {
          returnbool = true
          node.markPossible()
        }
        else {
          node
        }
      }
    }

    if (returnbool){
      val(new_Puzzle, _) = this.copy(Grid = new_Grid).solveRowCols()
      return (new_Puzzle, returnbool)
    }
    else{
      (this.copy(), returnbool)
    }
  }

  def startingNodesPos(): (Int, Int, Int, Int) = {
    var foundFirst = false

    var y_1 = 0
    var x_1 = 0
    var y_2 = 0
    var x_2 = 0

    for (y <- 0 until size_Y) {
      for (x <- 0 until size_X) {
        if (y == 0      && Grid(y)(x).North.State != CardinalStatus.Impossible){
          if(!foundFirst){
            foundFirst = true
            y_1 = y
            x_1 = x
          }
          else{
            y_2 = y
            x_2= x

            return (y_1, x_1, y_2, x_2)
          }
        }
        else if (y == size_Y-1 && Grid(y)(x).South.State != CardinalStatus.Impossible) {
          if (!foundFirst) {
            foundFirst = true
            y_1 = y
            x_1 = x
          }
          else {
            y_2 = y
            x_2 = x

            return (y_1, x_1, y_2, x_2)
          }
        }
        else if (x == 0      && Grid(y)(x).West.State != CardinalStatus.Impossible) {
          if (!foundFirst) {
            foundFirst = true
            y_1 = y
            x_1 = x
          }
          else {
            y_2 = y
            x_2 = x

            return (y_1, x_1, y_2, x_2)
          }
        }
        else if (x == size_Y-1 && Grid(y)(x).East.State != CardinalStatus.Impossible) {
          if (!foundFirst) {
            foundFirst = true
            y_1 = y
            x_1 = x
          }
          else {
            y_2 = y
            x_2 = x

            return (y_1, x_1, y_2, x_2)
          }
        }
      }
    }
    (0,0,0,0)
  }

  def loopFinder(): Boolean = {

    var changed: Boolean = false

    val statusMap: Array[Array[NodeStatus]] = Grid.map(_.map(_.Status))
    val loopMap: Array[Array[Int]] = Array.ofDim[Int](size_Y, size_X)

    var loopCounter: Int = 1;


    //There were options here to make it @tailrec but thex either add lists or stacks which just obfuscate the operational flow.
    def loopFinderStep(y: Int, x: Int, Dir: Int): Unit = {

      if (insideBounds(x, y)){

        if (loopMap(y)(x) == 0){


          loopMap(y)(x) = loopCounter //Set current node to have the current loop ID that is being looked at.

          if (Grid(y)(x).North.State == CardinalStatus.Confirmed && Dir != 3) {
            loopFinderStep(y - 1, x, 1)
          }
          if (Grid(y)(x).East.State == CardinalStatus.Confirmed && Dir != 4) {
            loopFinderStep(y, x + 1, 2)
          }
          if (Grid(y)(x).South.State == CardinalStatus.Confirmed && Dir != 1) {
            loopFinderStep(y + 1, x, 3)
          }
          if (Grid(y)(x).West.State == CardinalStatus.Confirmed && Dir != 2) {
            loopFinderStep(y, x - 1, 4)
          }
        }
      }
    }


    var foundNode: Boolean = true;

    for (y <- 0 until size_Y){
      for(x <- 0 until size_X){
        if(loopMap(y)(x) == 0){
          if (statusMap(y)(x) == NodeStatus.Empty || statusMap(y)(x) == NodeStatus.Impossible) {
            loopMap(y)(x) = -1
          }
          else{
            loopFinderStep(y, x, 0)
            loopCounter += 1; // increase the loop ID counter
          }
        }
      }
    }

    val(_1, _2, _3, _4) = startingNodesPos()
    val firstVal  = loopMap(_1)(_2)
    val secondVal = loopMap(_3)(_4)


    for (y <- 0 until size_Y) {
      for (x <- 0 until size_X) {
        if (loopMap(y)(x) == firstVal) {
          loopMap(y)(x) = secondVal
        }
      }
    }



    //println("Printing Loop IDs")
    //loopMap.foreach(row => println(row.mkString(" ")))
    //println(s"prelooper ${Grid(1)(3).East.State}")

    for (y <- 0 until size_Y) {
      for (x <- 0 until size_X) {
        if(loopMap(y)(x) != -1){
          if (Grid(y)(x).North.State == CardinalStatus.Empty && y != 0) {
            if(loopMap(y)(x) == loopMap(y - 1)(x)){
              Grid(y)(x).North.State = CardinalStatus.Impossible
              changed = true
            }
          }
          if (Grid(y)(x).East.State == CardinalStatus.Empty && x != size_X) {
            if(loopMap(y)(x) == loopMap(y)(x + 1)){
              Grid(y)(x).East.State = CardinalStatus.Impossible
              changed = true
            }
          }
          if (Grid(y)(x).South.State == CardinalStatus.Empty && y != size_Y) {
            if(loopMap(y)(x) == loopMap(y + 1)(x)){
              Grid(y)(x).South.State = CardinalStatus.Impossible
              changed = true
            }
          }
          if (Grid(y)(x).West.State == CardinalStatus.Empty && x != 0) {
            if(loopMap(y)(x) == loopMap(y)(x - 1)){
              Grid(y)(x).West.State = CardinalStatus.Impossible
              changed = true
            }
          }
          //loopMap.foreach(row => println(row.mkString(" ")))
          //println("test")
        }
      }
    }

    changed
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
        if (node.Status == NodeStatus.Empty) node.copy(Status = NodeStatus.Set)
        else node
      }
    } else rows
  }


  def findFirstPoint(begin_x: Int, begin_y: Int): Unit = {
    //println(s"starting firstpoint: ($begin_x, $begin_y)")
    breakable {
      //Hvis det skulle oppstå feil her så sett -1 etter size_Y/size_X
      for (y <- begin_x until size_Y) {
        for (x <- begin_x until size_X - 1) {
          if (!insideBounds(x-1, y) && Grid(y)(x).Status == NodeStatus.Empty) {
            findSecondPoint(y, x)
          }
          if (insideBounds(x+1, y)) {
            if (Grid(y)(x).Status == NodeStatus.Impossible
              && Grid(y)(x + 1).Status == NodeStatus.Empty) {
              findSecondPoint(y, x)
            }
          }
        }
      }

      //node == impossible, Høyre == empty/invalid/oob, over den til høyre == impossible/invalid

    }
  }

  def findSecondPoint(start_y: Int, start_x: Int): Unit = {
    //println(s"Checking secondpoint: ($start_x, $start_y)")
    breakable {
      //Hvis det skulle oppstå feil her så sett -1 etter size_Y/size_X
      for (x <- start_x until size_X) {


        if (Grid(start_y)(x).Status == NodeStatus.Confirmed
          || x == size_X
          && Grid(start_y)(x).Status != NodeStatus.Impossible) {
          //println(s"Going back to firstpoint: ($start_x, $start_y)")
          break //Fortsette der den var i findfirstpoint siden den ikke kan lukke området
        }

        if (!insideBounds(x+1, start_y) && insideBounds(x, start_y - 1)) {
          //Sjekker om den til høyre ikke er i griden og om den over er i griden
          if (Grid(start_y - 1)(x).Status == NodeStatus.Impossible && Grid(start_y)(x).Status == NodeStatus.Empty) {
            //Sjekker om den over er impossible siden den er i griden, og om noden er empty
            //println(s"Found secondpoint: ($x, $start_y)")
            checkNextYLevel(start_y, start_x, x + 1)
            //Fortsetter videre til neste funksjon
          }
        }

        if (!insideBounds(x, start_y - 1) && insideBounds(x+1, start_y)) {
          //Sjekker om den over ikke er i griden og om den til høyre er i griden
          if (Grid(start_y)(x + 1).Status == NodeStatus.Impossible && Grid(start_y)(x).Status == NodeStatus.Empty) {
            //Sjekker om den til høyre er impossible og om den er empty
            //println(s"Found secondpoint: ($x, $start_y)")
            checkNextYLevel(start_y, start_x, x + 1)
            //Fortsetter videre til neste funksjon
          }
        }
        if (!insideBounds(x, start_y - 1) && !insideBounds(x+1, start_y) && Grid(start_y)(x).Status == NodeStatus.Empty) {
          //Sjekker om både den over og den til høyre er utenfor griden, og om noden er empty
          //println(s"Found secondpoint: ($x, $start_y)")
          checkNextYLevel(start_y, start_x, x + 1)
          //Fortsetter videre til neste funksjon
        }
        if (insideBounds(x + 1, start_y) && insideBounds(x, start_y - 1)) {
          if (Grid(start_y)(x).Status == NodeStatus.Empty
            && Grid(start_y)(x + 1).Status == NodeStatus.Impossible
            && Grid(start_y - 1)(x).Status == NodeStatus.Impossible) {
            //Sjekker om nodes til høyre og over er Impossible
            //println(s"Found secondpoint: ($x, $start_y)")
            checkNextYLevel(start_y, start_x, x + 1)
            //Fortsetter videre til neste funksjon
          }
        }
      }
    }
  }

  def checkNextYLevel(start_y: Int, start_x: Int, second_x: Int): Unit = {

    breakable {
      for (y <- start_y+1 until size_Y) {
        var impossible_count = 0
        for (x <- start_x until second_x) {
          //println(s"Checking  this node in checknextylevel ($y, $x)")
          if (Grid(y)(x).Status == NodeStatus.Confirmed || Grid(y)(x).Status == NodeStatus.Set) {
            break
          }

          if (!insideBounds(x, y+1)) {
            impossible_count += 1
          }
          if (insideBounds(x, y+1)) {
            if (Grid(y + 1)(x).Status == NodeStatus.Impossible) {
              impossible_count += 1
            }
          }

        }
        //println(s"Impossible count at: ($impossible_count)")
        if (impossible_count == second_x - start_x) {
          //println(s"Checking point when impossiblecount is reached: ($start_x, $start_y, $second_x, $y)")
          changeEnclosedArea(start_y, y, start_x, second_x)

          break
        }
      }
    }
  }

  def changeEnclosedArea(start_y: Int, end_y: Int, start_x: Int, second_x: Int): Unit = {
    //println(s"Doing changes")
    for (y <- start_y until end_y + 1) {
      for (x <- start_x until second_x) {
        if (Grid(y)(x).Status == NodeStatus.Empty) {
          Grid(y)(x) = Grid(y)(x).markImpossible()
        }
      }
    }

  }

  def findAndEnclose(): Unit = {
    findFirstPoint(0, 0)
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




  def markOutSingles(): ( Boolean) = {


    //Do the code that takes the solved rows and cols and returns a new puzzle
    //return true if something changed

    var returnbool :Boolean = false
    var skipCheck :Boolean = false


    for (x <- 0 until size_X) {
      for (y <- 0 until size_Y){
        if(Grid(y)(x).Status == NodeStatus.Empty){
          if (remainingRowColHints(y, x) == (1, 1) && !hasReachableNeighbour(y, x)) {
            Grid(y)(x) = Grid(y)(x).markImpossible()
            returnbool = true
          }
          else if (Grid(y)(x).isCorner()){
            if (remainingColHints(x) == 1 && !hasReachableNeighbour_Col(y, x)) {
              Grid(y)(x) = Grid(y)(x).markImpossible()
              returnbool = true
            }

            else if (remainingRowHints(y) == 1 && !hasReachableNeighbour_Row(y, x)) {
              Grid(y)(x) = Grid(y)(x).markImpossible()
              returnbool = true
            }
          }
        }
      }
    }
    returnbool
  }


  def remainingRowHints(y: Int): Int = {
    return (HintRow(y) - nodeSum(getRow(y)))
  }

  def remainingColHints(x: Int): Int = {
    return (HintCol(x) - nodeSum(getCol(x)))
  }

  def remainingRowColHints(y: Int, x: Int): (Int, Int) = {
    return (remainingRowHints(y), remainingColHints(x))
  }


  def hasReachableNeighbour_Col(y: Int, x: Int): Boolean = {
    var returnBool: Boolean = false
    if (insideBounds(x, y - 1)) {
      if ((Grid(y - 1)(x).Status == NodeStatus.Confirmed || Grid(y - 1)(x).Status == NodeStatus.Set) && Grid(y)(x).North.State != CardinalStatus.Impossible) {
        returnBool = true
      }
    }
    if (insideBounds(x, y + 1)) {
      if ((Grid(y + 1)(x).Status == NodeStatus.Confirmed || Grid(y + 1)(x).Status == NodeStatus.Set) && Grid(y)(x).South.State != CardinalStatus.Impossible) {
        returnBool = true
      }
    }
    returnBool
  }
  def hasReachableNeighbour_Row(y: Int, x: Int): Boolean = {
    var returnBool: Boolean = false
    if (insideBounds(x - 1, y)) {
      if ((Grid(y)(x - 1).Status == NodeStatus.Confirmed || Grid(y)(x - 1).Status == NodeStatus.Set) && (Grid(y)(x).West.State != CardinalStatus.Impossible)) {
        returnBool = true
      }
    }
    if (insideBounds(x + 1, y)) {
      if ((Grid(y)(x + 1).Status == NodeStatus.Confirmed || Grid(y)(x + 1).Status == NodeStatus.Set) && Grid(y)(x).East.State != CardinalStatus.Impossible) {
        returnBool = true
      }
    }
    returnBool
  }

  def hasReachableNeighbour(y: Int, x: Int): Boolean = {
     return (hasReachableNeighbour_Col(y, x) || hasReachableNeighbour_Row(y, x))
  }

}//puzzle end
