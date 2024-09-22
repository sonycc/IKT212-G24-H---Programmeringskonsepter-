/**
 0- None
 1- vertical
 2- Horizontal
 3- NW
 4- NE
 5- SW
 6- SE
 */
enum NodeDirection:
  case None, Vertical, Horizontal, NW, NE, SW, SE



/**
 0- Empty
 1- Confirmed
 2- Impossible
 3- Set
 */
enum NodeStatus:
  case Empty, Confirmed, Impossible, Set

  def toInt: Int = this match {
    case NodeStatus.Empty => 0
    case NodeStatus.Confirmed => 1
    case NodeStatus.Impossible => 2
    case NodeStatus.Set => 4
  }



/**
 Instantiates a node class with default values set to be an empty node with no direction unless otherwise set
 */
case class Node(
                 Direction: NodeDirection = NodeDirection.None,
                 Status: NodeStatus = NodeStatus.Empty,
                 North: Cardinal = new Cardinal,
                 West: Cardinal = new Cardinal,
                 East: Cardinal = new Cardinal,
                 South: Cardinal = new Cardinal
               ) {




  def debugPrint(): Unit = {
    println("##DEBUG PRINT NODE##")
    println(s"Direction:$Direction")
    println(s"Status:   $Status")
    println(s"North:    ${North.State}")
    println(s"West:     ${West.State}")
    println(s"East:     ${East.State}")
    println(s"South:    ${South.State}")
    println("##DEBUG PRINT DONE##")
    println()
  }


  def Print(): Unit = {
    Direction match
      case NodeDirection.Vertical => print("║")
      case NodeDirection.Horizontal => print("═")
      case NodeDirection.NE => print("╚")
      case NodeDirection.NW => print("╝")
      case NodeDirection.SE => print("╔")
      case NodeDirection.SW => print("╗")
      case _ =>
        if (Status == NodeStatus.Confirmed) print("+")
        else if (Status == NodeStatus.Impossible) print ("x")
        else print("_")
  }

  private def anyDirectionConfirmed(): Boolean = {
    Seq(North.State, South.State, East.State, West.State).contains(CardinalStatus.Confirmed)
  }

  private def directionSum(): Int = {
    Seq(North.State, South.State, East.State, West.State).count(_ != CardinalStatus.Impossible)
  }

  def confirmedDirectionSum(): Int = {
    Seq(North.State, South.State, East.State, West.State).count(_ == CardinalStatus.Confirmed)
  }

  def solve(): (Node, Boolean, Byte) = { //Node to return, Boolean if something changed, Byte for the direction(s) that was changed.
    if (Status == NodeStatus.Set){ // Already solved
      if (NodeDirection != NodeDirection.None){
        return (this, false, 0)
      }
      //direction not set.
    }
    if (Status == NodeStatus.Impossible) { //already marked impossible
      if (directionSum() == 0) { // result is 0
        return (this, false, 0)
      }
      else {
        return (this.markImpossible(), true, 0)
      }
    }
    else if (directionSum() <= 1) { // result is 1
      //only 1 direction is left meaning the cell is impossible
      return (this.markImpossible(), true, 0)
    }

    else if (Status == NodeStatus.Confirmed){
      if (confirmedDirectionSum() == 2){
        if(North.State == CardinalStatus.Empty) {North.State = CardinalStatus.Impossible}
        if(South.State == CardinalStatus.Empty) {South.State = CardinalStatus.Impossible}
        if(West.State == CardinalStatus.Empty)  {West.State = CardinalStatus.Impossible}
        if(East.State == CardinalStatus.Empty)  {East.State = CardinalStatus.Impossible}
      }
      if (directionSum() == 2){
        if (North.State != CardinalStatus.Impossible && South.State != CardinalStatus.Impossible) {
          North.State = CardinalStatus.Confirmed
          South.State = CardinalStatus.Confirmed
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.Vertical), true, 0)
          // 1 Vertical
        }
        else if (East.State  != CardinalStatus.Impossible && West.State  != CardinalStatus.Impossible) {
          West.State = CardinalStatus.Confirmed
          East.State = CardinalStatus.Confirmed
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.Horizontal), true, 0)
          // 2 Horizontal
        }
        else if (North.State != CardinalStatus.Impossible && West.State != CardinalStatus.Impossible) {
          North.State = CardinalStatus.Confirmed
          West.State = CardinalStatus.Confirmed
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.NW), true, 0)
          //3 NW
        }
        else if (North.State != CardinalStatus.Impossible && East.State != CardinalStatus.Impossible) {
          North.State = CardinalStatus.Confirmed
          East.State = CardinalStatus.Confirmed
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.NE), true, 0)
          //4 NE
        }
        else if (South.State != CardinalStatus.Impossible && West.State != CardinalStatus.Impossible) {
          South.State = CardinalStatus.Confirmed
          West.State = CardinalStatus.Confirmed
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.SW), true, 0)
          //5 SW
        }
        else if (South.State != CardinalStatus.Impossible && East.State != CardinalStatus.Impossible) {
          South.State = CardinalStatus.Confirmed
          East.State = CardinalStatus.Confirmed
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.SE), true, 0)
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
      return (this.copy(Status = NodeStatus.Confirmed), true, 0)
    }
    else{ //All else fails
      return (this, false, 0)
    }
  }


  def markImpossible(): Node ={
    North.State = CardinalStatus.Impossible
    South.State = CardinalStatus.Impossible
    East.State = CardinalStatus.Impossible
    West.State = CardinalStatus.Impossible
    this.copy(Status = NodeStatus.Impossible)
  }

  def markPossible(): Node = {
    this.copy(Status = NodeStatus.Confirmed)
  }

  def isUnSet(): Boolean = {
    if (Status == NodeStatus.Set || Status == NodeStatus.Impossible){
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
  
  def isCorner(): Boolean = {
    if ((North.State == CardinalStatus.Impossible || South.State == CardinalStatus.Impossible)
    && (West.State == CardinalStatus.Impossible || East.State == CardinalStatus.Impossible)){
      true
    }
    else{
      false
    }
  }
  
}// End of Node



