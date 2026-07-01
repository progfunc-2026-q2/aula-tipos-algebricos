sealed trait MyList[+A]
case object MyNil extends MyList[Nothing]
case class Cons[A](head: A, tail: MyList[A]) extends MyList[A]

def sum(list: MyList[Int]): Int = list match {
  case MyNil => 0
  case Cons(head, tail) => head + sum(tail)
}

def concat[A](list1: MyList[A], list2: MyList[A]): MyList[A] = list1 match {
  case MyNil => list2
  case Cons(head, tail) => Cons(head, concat(tail, list2))
}


@main def runListSum(): Unit = {
  val numbers: MyList[Int] = Cons(1, Cons(2, Cons(3, MyNil)))
  println(s"Soma: ${sum(numbers)}")
}

@main def runListConcat(): Unit = {
  val list1: MyList[Int] = Cons(1, Cons(2, MyNil))
  val list2: MyList[Int] = Cons(3, Cons(4, MyNil))
  val concatenated: MyList[Int] = concat(list1, list2)
  println(s"Concatenado: $concatenated")
}