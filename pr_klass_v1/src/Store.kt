class Store(
    val name: String,
    var address: String,
    var isOpen: Boolean
) {

    fun open() {
        if (!isOpen) {
            isOpen = true
            println("$name открыт!")
        }
    }

    fun close() {
        if (isOpen) {
            isOpen = false
            println("$name закрыт!")
        }
    }

    fun info() {
        val status = if (isOpen) "открыт" else "закрыт"
        println("Название: $name")
        println("Адресс: $address")
        println("Статус магазина: $status")
    }
}