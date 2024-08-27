class Node {



  val Direction: Int = 0
  /*
    0- Null
    1- veritkal
    2- Horisontal
    3- NW
    4- NE
    5- SW
    6- SE
   */


  val Status: Int = 0
  /*
    0- Empty
    1- Confirmed
    2- Impossible
    3- Set
   */

  val North: Boolean = true
  val South: Boolean = true
  val East: Boolean = true
  val West: Boolean = true
  /*
    0- Empty
    1- Confirmed
    2- Impossible
   */



  def Print(): Unit = {
    print(Direction)
  }

  /*
  if Confirmed and 2 directions impossible
    -Status = Set

  if 3 directions impossible
    -Status = impossible


   */
}


