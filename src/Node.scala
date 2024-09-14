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


/**
 North, East, South, West

 0 - Empty
 1 - Confirmed
 2- Impossible
 */
enum Cardinal:
  case Empty, Confirmed, Impossible




/**
 Instantiates a node class with default values set to be an empty node with no direction unless otherwise set
 */
case class Node(
                 Direction: NodeDirection = NodeDirection.None,
                 Status: NodeStatus = NodeStatus.Empty,
                 North: Cardinal = Cardinal.Empty,
                 West: Cardinal = Cardinal.Empty,
                 East: Cardinal = Cardinal.Empty,
                 South: Cardinal = Cardinal.Empty
               ) {




  def debugPrint(): Unit = {
    println("##DEBUG PRINT NODE##")
    println(Direction)
    println(Status)
    println(North.hashCode())
    println(West.hashCode())
    println(East.hashCode())
    println(South.hashCode())
    println("##DEBUG PRINT DONE##")
    println()
  }


  def Print(): Unit = {
    Direction match
      case NodeDirection.Vertical => print("║")
      case NodeDirection.Horizontal => print("═")
      case NodeDirection.NW => print("╝")
      case NodeDirection.NE => print("╚")
      case NodeDirection.SW => print("╗")
      case NodeDirection.SE => print("╔")
      case _ =>
        if (Status == NodeStatus.Confirmed) print("+")
        else if (Status == NodeStatus.Impossible) print ("x")
        else print("_")
  }

  private def anyDirectionConfirmed(): Boolean = {
    Seq(North, South, East, West).contains(Cardinal.Confirmed)
  }

  private def directionSum(): Int = {
    Seq(North, South, East, West).count(_ != Cardinal.Impossible)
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
        return (this.copy(North = Cardinal.Impossible, South = Cardinal.Impossible, East = Cardinal.Impossible, West = Cardinal.Impossible), true, 0)
      }
    }
    else if (directionSum() == 1) { // result is 1
      //only 1 direction is left meaning the cell is impossible
      return (this.copy(Status = NodeStatus.Impossible, North = Cardinal.Impossible, South = Cardinal.Impossible, East = Cardinal.Impossible, West = Cardinal.Impossible), true, 0)
    }

    else if (Status == NodeStatus.Confirmed){
      if (directionSum() == 2){
        println("Status confirmed and only 2 directions")
        if (North != Cardinal.Impossible && South != Cardinal.Impossible) {
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.Vertical, North = Cardinal.Confirmed, South = Cardinal.Confirmed), true, 0)
          // 1 Vertical
        }
        else if (East  != Cardinal.Impossible && West  != Cardinal.Impossible) {
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.Horizontal, West = Cardinal.Confirmed, East = Cardinal.Confirmed), true, 0)
          // 2 Horizontal
        }
        else if (North != Cardinal.Impossible && West != Cardinal.Impossible) {
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.NW, North = Cardinal.Confirmed, West = Cardinal.Confirmed), true, 0)
          //3 NW
        }
        else if (North != Cardinal.Impossible && East != Cardinal.Impossible) {
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.NE, North = Cardinal.Confirmed, East = Cardinal.Confirmed), true, 0)
          //4 NE
        }
        else if (South != Cardinal.Impossible && West != Cardinal.Impossible) {
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.SW, South = Cardinal.Confirmed, West = Cardinal.Confirmed), true, 0)
          //5 SW
        }
        else if (South != Cardinal.Impossible && East != Cardinal.Impossible) {
          return (this.copy(Status = NodeStatus.Set, Direction = NodeDirection.SE, South = Cardinal.Confirmed, East = Cardinal.Confirmed), true, 0)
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
    this.copy(Status = NodeStatus.Impossible, North = Cardinal.Impossible, South = Cardinal.Impossible, East = Cardinal.Impossible, West = Cardinal.Impossible)
  }

  def markPossible(): Node = {
    this.copy(Status = NodeStatus.Confirmed)
  }

  def isUnSet(): Boolean = {
    if (Status == NodeStatus.Confirmed || Status == NodeStatus.Empty){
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


