package result

sealed trait Result[T]
case class Success[T](value: T) extends Result[T]
case class Failure[T](error: String) extends Result[T]
case class Pending[T](message: String) extends Result[T]


def divide(a: Int, b: Int): Result[Int] = {
  if (b == 0) Failure("Division by zero")
  else Success(a / b)
}

@main def testResult = {
    println(divide(10, 2))
    println(divide(10, 0))
}

def handleResult[T](result: Result[T]): String = result match {
  case Success(value) => s"Operação bem-sucedida: $value"
  case Failure(error) => s"Operação falhou: $error"
  case Pending(message) => s"Operação pendente: $message"
  case _ => "Resultado desconhecido"
}
@main def runResultExample(): Unit = {
  val successResult: Result[Int] = Success(42)
  val failureResult: Result[Int] = Failure("Erro desconhecido")
  val pendingResult: Result[Int] = Pending("Aguardando confirmação")

  println(handleResult(successResult))
  println(handleResult(failureResult))
  println(handleResult(pendingResult))
  println(handleResult(null))
}
