package patternFlavors

case class Person(name: String, age: Int)

@main def variableDestructuring(): Unit = {

  val person = Person("Alice", 30)
  val Person(name, age) = person
  println(s"Name: $name, Age: $age")
}

sealed trait Shape
case class Circle(radius: Double) extends Shape
case class Rectangle(width: Double, height: Double) extends Shape
case class Triangle(base: Double, height: Double) extends Shape

def area(shape: Shape): Option[Double] = shape match {
  case Circle(radius)           => Some(Math.PI * radius * radius)
  case Rectangle(width, height) => Some(width * height)
  case Triangle(base, height)   => Some(0.5 * base * height)
  case _                        => None // Caso padrão para tipos não tratados
}

@main def runAreaCalculations(): Unit = {
  val shapes: List[Shape] = List(
    Circle(5),
    Rectangle(4, 6),
    Triangle(3, 7)
  )

  shapes.foreach { shape =>
    val result = area(shape)

    println(s"Área: ${result.getOrElse("Desconhecida")}")
  }
}

@main def parameterDestructuring(): Unit = {
  val person = Person("Alice", 30)
  val Person(name, age) = person
  println(s"Name: $name, Age: $age")
}

def processList(list: List[Int]): String = list match {
  case Nil => "Lista vazia"
  case head :: tail => s"Cabeça: $head, Resto: ${tail.mkString(", ")}"
}

@main def runListExample(): Unit = {
  val list1 = List(1, 2, 3)
  val list2 = List.empty[Int]

  println(processList(list1)) // Cabeça: 1, Resto: 2, 3
  println(processList(list2)) // Lista vazia
}

case class Address(street: String, city: String)
case class Customer(name: String, address: Address)

def customerInfo(customer: Customer): String = customer match {
  case Customer(name, Address(street, city)) =>
    s"Nome: $name\nEndereço: $street, $city"
}

@main def runCustomerExample(): Unit = {
  val customer = Customer("Alice", Address("123 Main St", "Wonderland"))
  println(customerInfo(customer))
}