package aespinozaeva1.modelo



class ItemMenu(val nombre: String, val precio: String) {
    fun precioInt(): Int {
        return precio.toIntOrNull() ?: 0
    }
}
