import scala.io.StdIn.{readInt, readLine}
import scala.util.control.Breaks.break
import scala.util.control.Exception

object ScalaTest  extends App{

  /* 1. Объявление переменных */
  private val age: Int = 25
  private val weight: Double = 70.5
  val name: String = "Иван"
  private val isStudent: Boolean = true

  println(s"Возраст: $age")
  println(s"Вес: $weight")
  println(s"Имя: $name")
  println(s"Студент: $isStudent")

  /* 2. Функция для суммы двух чисел */
  private def sum(a: Int, b: Int): Int = a + b

  private val sumResult = sum(10, 20)
  println(s"Сумма: $sumResult")

  /* 3. Функция для определения возрастной категории */
  private def getAgeCategory(age: Int): String = {
    if (age < 18) "Молодой" else "Взрослый"
  }

  private val ageCategory = getAgeCategory(age)
  println(s"Возраст $age: $ageCategory")

  /* 4. Цикл от 1 до 10 */
  for (i <- 1 to 10) println(s"$i ")

  /* 5. Вывод списка имён */
  private val studentNames = List("Анна", "Петр", "Мария", "Алексей", "Елена")
  for (student <- studentNames) {
    println(student)
  }

  /* 6. Программа с вводом данных */
  println("Введите ваше имя: ")
  private val userName = readLine()

  private def readAge(): Int = {
    println("Введите ваш возраст: ")
    try {
      val age = readInt()
      if (age > 0) age
      else {
        println("Возраст должен быть положительным числом")
        readAge()
      }
    } catch {
      case _: Exception =>
        println(s"Ошибка ввода")
        readAge()
    }
  }

  private val userAge = readAge()

  private def readStatus(): Boolean = {
    println("Вы женаты/замужем? (да/нет): ")
    readLine().trim.toLowerCase match {
      case "да" => true
      case "нет" => false
      case _ =>
        println("Пожалуйста, ответьте 'да' или 'нет'")
        readStatus()
    }
  }

  private val userStatus = readStatus()


  println(s"Имя: $userName")
  println(s"Возраст: $userAge")
  println(s"Возрастная категория: " + getAgeCategory(userAge))
  println(s"Статус: ${if (userStatus)  "женат/замужем" else "не женат/не замужем"}")
  println()

  /* 7. Работа с for comprehension */
  private val numbers = (1 to 10).toList
  println("Исходный список:")
  numbers.foreach(println)

  private val squares = for (n <- numbers) yield n * n
  println("Новый список:")
  squares.foreach(println)

  private val evenNumbers = for {
    n <- numbers
    if n % 2 == 0
  } yield n
  println("Четные:")
  evenNumbers.foreach(println)
}
