package Records

data class Celda(
    val fila: Int,
    val col: Int,
    val canWay: Boolean,
    val up: Vecino?,
    val right: Vecino?,
    val bottom: Vecino?,
    val left: Vecino?
)
