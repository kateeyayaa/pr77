open class Train(
    var number: Int,
    var departurePoint: String,
    var destinationPoint: String,
    var departureDate: String,
    var departureTime: String,
    var travelTime: Int
) {

    open fun printInfo() {
        println("\nНомер поезда: $number")
        println("Откуда: $departurePoint")
        println("Куда: $destinationPoint")
        println("Дата: $departureDate")
        println("Время отправления: $departureTime")
        println("Время в пути: $travelTime часов")
    }

    fun isLongTrip(): Boolean {
        return travelTime > 10
    }

    fun changeTravelTime(newTime: Int) {
        travelTime = newTime
    }
}


class ExpressTrain(
    number: Int,
    departurePoint: String,
    destinationPoint: String,
    departureDate: String,
    departureTime: String,
    travelTime: Int,
    var extraService: String
) : Train(number, departurePoint, destinationPoint, departureDate, departureTime, travelTime) {

    override fun printInfo() {
        super.printInfo()
        println("Дополнительный сервис: $extraService")
    }
}


fun main() {

    val trains = Array<Train>(1) { i ->

        println("\nВведите данные для поезда №${i+1}")

        print("Номер: ")
        val number = readLine()!!.toInt()

        print("Пункт отправления: ")
        val departure = readLine()!!

        print("Пункт назначения: ")
        val destination = readLine()!!

        print("Дата отправления: ")
        val date = readLine()!!

        print("Время отправления: ")
        val time = readLine()!!

        print("Время в пути (часы): ")
        val travelTime = readLine()!!.toInt()

        print("Это экспресс? (да/нет): ")
        val type = readLine()!!

        if (type.lowercase() == "да") {
            print("Дополнительный сервис: ")
            val service = readLine()!!
            ExpressTrain(number, departure, destination, date, time, travelTime, service)
        } else {
            Train(number, departure, destination, date, time, travelTime)
        }
    }

    println("\n Информация о поездах ")

    for (train in trains) {
        train.printInfo()
        println("Долгая поездка: ${train.isLongTrip()}")
        println("----------------------")
    }
}