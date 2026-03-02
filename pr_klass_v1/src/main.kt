fun main() {
    try {
        val stores = mutableListOf<Store>()
        println("Сколько магазинов хотите открыть?")
        val count = readln()!!.toInt()
        if (count <= 0) {
            println("Вы не можете создать 0 или отрицательное колличество магазинов!")
        }
        else {
            for (i in 1..count) {
                println("\nМагазин $i")
                println("Название: ")
                val name = readln()!!.toString()
                println("Адрес: ")
                val address = readln()!!.toString()
                var isOpen = false
                while (true) {
                    print("Открыт? (да/нет): ")
                    val ans = readln().lowercase()
                    if (ans == "да") {
                        isOpen = true
                        break
                    } else if (ans == "нет") {
                        isOpen = false
                        break
                    } else {
                        println("Введите 'да' или 'нет'!")
                    }
                }

                stores.add(Store(name, address, isOpen))
            }
            while (true) {
                println("\nЧто хотите сделать?")
                println("1 - открыть")
                println("2 - закрыть")
                println("3 - информация")
                println("4 - информация по всем магазинам")
                println("0 - выход")
                println("Выбор: ")
                when (readln()!!.toInt()) {
                    1 -> {
                        print("Номер магазина: ")
                        val num = readln().toInt()
                        if (num in 1..stores.size) {
                            stores[num - 1].open()
                        } else {
                            println("Ошибка! Введите номер от 1 до ${stores.size}")
                        }
                    }

                    2 -> {
                        print("Номер магазина: ")
                        val num = readln().toInt()
                        if (num in 1..stores.size) {
                            stores[num - 1].close()
                        } else {
                            println("Ошибка! Введите номер от 1 до ${stores.size}")
                        }
                    }

                    3 -> {
                        print("Номер магазина: ")
                        val num = readln().toInt()
                        if (num in 1..stores.size) {
                            stores[num - 1].info()
                        } else {
                            println("Ошибка! Введите номер от 1 до ${stores.size}")
                        }
                    }

                    4 -> {
                        println("\nВсе магазины:")
                        for (i in 0..stores.size - 1) {
                            println("Магазин №${i + 1}")
                            stores[i].info()
                        }
                    }

                    0 -> return
                    else -> println("Ошибка")
                }
                println("Нажмите Enter для продолжения")
                val input = readln()
            }
        }
    } catch (e: Exception) {
        println(e.message)
    }
}
