case class Node(
                 Direction: Int = 0,
                 Status: Int = 0,
                 North: Boolean = true,
                 South: Boolean = true,
                 East: Boolean = true,
                 West: Boolean = true
               ) {

  /*
    val Direction: Int = 0
    0- Null
    1- veritkal
    2- Horisontal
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
    val North: Boolean = true
    val South: Boolean = true
    val East: Boolean = true
    val West: Boolean = true

    True - Empty
    False - Impossible
   */



  def Print(): Unit = {
    print(Direction)
  }

  def directionSum(): Int = {
    Seq(North, South, East, West).count(_ == true)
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
        return (this.copy(North = false, South = false, East = false, West = false), true, 0)
      }
    }
    else if (directionSum() == 1) { // result is 1
      //only 1 direction is left meaning the cell is impossible
      return (this.copy(Status = 2, North = false, South = false, East = false, West = false), true, 0)
    }

    else if (Status == 1){
      if (directionSum() == 2){
        if (North && South) {
          return (this.copy(Status = 3, Direction = 3), true, 0)
          // 1 Vertical
        }
        else if (East && West) {
          return (this.copy(Status = 3, Direction = 2), true, 0)
          // 2 Horizontal
        }
        else if (North && West) {
          return (this.copy(Status = 3, Direction = 3), true, 0)
          //3 NW
        }
        else if (North && East) {
          return (this.copy(Status = 3, Direction = 4), true, 0)
          //4 NE
        }
        else if (South && West) {
          return (this.copy(Status = 3, Direction = 5), true, 0)
          //5 SW
        }
        else if (South && East) {
          return (this.copy(Status = 3, Direction = 6), true, 0)
          //6 SE
        }
        else
        {
          throw IllegalStateException("sum of directions == 2 but no 2 directions found")
        }
        return (this.copy(Status = 3), true, 0)
      }
      else {
        throw IllegalStateException("sum of directions == 2 but no 2 directions found")
      }
    }




    else{ //All else fails
      return (this, false, 0)
    }
  }


  def threeWays(): Boolean = {
    if (Seq(North, South, East, West).count(_ == true) == 3) {
      true
    } else {
      false
    }
  }
}


