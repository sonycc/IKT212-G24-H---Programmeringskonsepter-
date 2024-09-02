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



  def threeWays(): Boolean = {
    if (Seq(North, South, East, West).count(_ == true) == 3) {
      true
    } else {
      false
    }
  }
}


