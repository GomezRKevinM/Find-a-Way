fun main() {
    val FILAS = 8
    val COLS  = 10

    println("=== BÚSQUEDA DE RUTAS — Kotlin (data class + BFS) ===")
    println("Mapa: ${FILAS}x${COLS}  |  Inicio: [0,0]  |  Fin: [${FILAS-1},${COLS-1}]")

    val mapa = buildMap(FILAS, COLS)
    val ruta = bfs(mapa)

    printMapa(mapa, ruta)

    println()
    if (ruta != null) {
        println("✔ Ruta encontrada (${ruta.size} pasos):")
        println(ruta.joinToString(" → ") { "[${it.fila},${it.col}]" })
    } else {
        println("✘ No existe camino del inicio al fin.")
    }
}