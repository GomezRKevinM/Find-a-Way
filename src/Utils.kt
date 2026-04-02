import Records.Celda
import Records.Vecino

fun buildMap(filas: Int, cols: Int): Array<Array<Celda>>{
    val libre = Array(filas){
            f -> Array(cols){
            c -> if((f == 0 && c == 0) || (f == filas - 1 && c == cols - 1)) true
    else Math.random() > 0.35
    }
    }

    return Array(filas){ f ->
        Array(cols){ c ->
            fun vecino(nf: Int, nc: Int): Vecino? =
                if (nf in 0 until filas && nc in 0 until cols && libre[nf][nc])
                    Vecino(nf,nc) else null

            Celda(
                fila = f,
                col = c,
                canWay = libre[f][c],
                up = vecino(f -1,c),
                right = vecino(f,c + 1),
                bottom = vecino(f + 1,c),
                left = vecino(f,c - 1),
            )
        }
    }
}

fun bfs(mapa: Array<Array<Celda>>): List<Vecino>?{
    val filas = mapa.size
    val cols  = mapa[0].size
    val inicio = Vecino(0, 0)
    val fin    = Vecino(filas - 1, cols - 1)

    if (!mapa[0][0].canWay || !mapa[fin.fila][fin.col].canWay) return null

    val cola = ArrayDeque<List<Vecino>>()
    cola.add(listOf(inicio))

    val visitado = Array(filas) { BooleanArray(cols) }
    visitado[0][0] = true

    while (cola.isNotEmpty()) {
        val camino = cola.removeFirst()
        val actual = camino.last()

        if (actual == fin) return camino

        val celda = mapa[actual.fila][actual.col]

        // recorrer vecinos en orden: arriba, derecha, abajo, izquierda
        listOfNotNull(celda.up, celda.right, celda.bottom, celda.left)
            .filter { !visitado[it.fila][it.col] }
            .forEach {
                visitado[it.fila][it.col] = true
                cola.add(camino + it)
            }
    }
    return null
}

fun printMapa(mapa: Array<Array<Celda>>, ruta: List<Vecino>?) {
    val enRuta = ruta?.toSet() ?: emptySet()

    println("\nMapa  ( S=inicio  E=fin  *=ruta  █=obstáculo  ·=libre )")
    println("  " + (0 until mapa[0].size).joinToString(" ") { it.toString().padStart(2) })

    mapa.forEachIndexed { f, fila ->
        print("${f.toString().padStart(2)} ")
        fila.forEachIndexed { c, celda ->
            val simbolo = when {
                f == 0 && c == 0                              -> " S "
                f == mapa.size-1 && c == mapa[0].size-1       -> " E "
                Vecino(f, c) in enRuta                        -> " * "
                !celda.canWay                                 -> " █ "
                else                                          -> " · "
            }
            print(simbolo)
        }
        println()
    }
}