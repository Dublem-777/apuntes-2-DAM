class NotificacionBuilder () {
    var title = "Notificación Genérica"
    var body = "Este es un mensaje por defecto"
    var priority = "Baja"

    fun build(): String{
        return "$title (Prioridad: $priority): $body"
    }

}

fun crearNotificacionPersonalizada(){

}


