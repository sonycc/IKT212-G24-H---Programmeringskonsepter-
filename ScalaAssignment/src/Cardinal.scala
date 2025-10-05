/**
 * North, East, South, West
 *
 * 0 - Empty
 * 1 - Confirmed
 * 2- Impossible
 */
enum CardinalStatus:
  case Empty, Confirmed, Impossible
  

case class Cardinal(
                var State: CardinalStatus = CardinalStatus.Empty
              )
