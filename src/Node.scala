case class Node(
                 Direction: Int = 0,
                 Status: Int = 0,
                 North: Int = 0,
                 West: Int = 0,
                 East: Int = 0,
                 South: Int = 0
) {

  /*
    val Direction: Int = 0
    0- Null
    1- vertical
    2- Horizontal
    3- NW
    4- NE
    5- SW
    6- SE
   */


  /*
    val Status: Int = 0

    0- Empty
    1- Confirmed
    2- Impossible
    3- Set
   */

  /*
    North, East, South, West
    -1 - Impossible
     0 - Empty
     1 - Confirmed
   */

  def debugPrint(): Unit = {
    println("##DEBUG PRINT NODE##")
    println(Direction)
    println(Status)
    println(North)
    println(West)
    println(East)
    println(South)
    println("##DEBUG PRINT DONE##")
    println()
  }


  def Print(): Unit = {
    Direction match
      case 1 => print("║")
      case 2 => print("═")
      case 3 => print("╝")
      case 4 => print("╚")
      case 5 => print("╗")
      case 6 => print("╔")
      case _ =>
        if (Status == 1) print("+")
        else if (Status == 2) print ("x")
        else print("_")
  }

  def anyDirectionConfirmed(): Boolean = {
    Seq(North, South, East, West).exists(_ == 1)
  }

  def directionSum(): Int = {
    println()
    println("Direction summing")
    println(North)
    println(West)
    println(East)
    println(South)

    val test = Seq(North, South, East, West).count(_ != -1)
    print("directionSum = ")
    println(test)
    test
  }

  def solve(): (Node, Boolean, Byte) = { //Node to return, Boolean if something changed, Byte for the direction(s) that was changed.
    if (Status == 3){ // Already solved
      if (Direction != 0){
        return (this, false, 0)
      }
      //direction not set.
    }
    if (Status == 2) { //already marked impossible
      if (directionSum() == 0) { // result is 0
        return (this, false, 0)
      }
      else {
        return (this.copy(North = -1, South = -1, East = -1, West = -1), true, 0)
      }
    }
    else if (directionSum() == 1) { // result is 1
      //only 1 direction is left meaning the cell is impossible
      return (this.copy(Status = 2, North = -1, South = -1, East = -1, West = -1), true, 0)
    }

    else if (Status == 1){
      if (directionSum() == 2){
        println("Status confirmed and only 2 directions")
        if (North != -1 && South != -1) {
          return (this.copy(Status = 3, Direction = 3), true, 0)
          // 1 Vertical
        }
        else if (East  != -1 && West  != -1) {
          return (this.copy(Status = 3, Direction = 2), true, 0)
          // 2 Horizontal
        }
        else if (North != -1 && West != -1) {
          return (this.copy(Status = 3, Direction = 3), true, 0)
          //3 NW
        }
        else if (North != -1 && East != -1) {
          return (this.copy(Status = 3, Direction = 4), true, 0)
          //4 NE
        }
        else if (South != -1 && West != -1) {
          return (this.copy(Status = 3, Direction = 5), true, 0)
          //5 SW
        }
        else if (South != -1 && East != -1) {
          return (this.copy(Status = 3, Direction = 6), true, 0)
          //6 SE
        }
        else
        {
          throw IllegalStateException("sum of directions == 2 but no 2 directions found")
        }
      }
      else {
        return (this,false, 0)
      }
    }
    else if (anyDirectionConfirmed()){
      return (this.copy(Status = 1), true, 0)
    }
    else{ //All else fails
      return (this, false, 0)
    }
  }


  def markImpossible(): Node ={
    this.copy(Status = 2, North = -1, South = -1, East = -1, West = -1)
  }

  def markPossible(): Node = {
    this.copy(Status = 1)
  }

  def isUnSet(): Boolean = {
    if (Status == 2 || Status == 4){
      true
    }
    else{
      false
    }

  }

  def threeWays(): Boolean = {
    if (directionSum() == 3) {
      true
    } else {
      false
    }
  }
}


