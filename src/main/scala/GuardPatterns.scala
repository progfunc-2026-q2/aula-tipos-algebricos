package guardPatterns

case class Item(name: String, price: Double)

sealed trait ItemCategory
case class Cheap(item: Item) extends ItemCategory
case class ModeratelyPriced(item: Item) extends ItemCategory
case class Expensive(item: Item) extends ItemCategory
case class Unknown(item: Item) extends ItemCategory

def categorizeItem(item: Item): ItemCategory = {
  item match {
    case Item(n, p) if p < 10.0                => Cheap(item)
    case Item(n, p) if p >= 10.0 && p <= 100.0 => ModeratelyPriced(item)
    case Item(n, p) if p > 100.0               => Expensive(item)
    case _                                     => Unknown(item)
  }
}

def main(args: Array[String]): Unit = {
  println(
    categorizeItem(Item("Pen", 1.50))
  ) // Output: Pen is a cheap item (1.5).
  println(
    categorizeItem(Item("Book", 25.00))
  ) // Output: Book is a moderately priced item (25.0).
  println(
    categorizeItem(Item("Laptop", 1200.00))
  ) // Output: Laptop is an expensive item (1200.0).
}
