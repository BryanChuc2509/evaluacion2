package com.example.myapplication

/**
 * Project: My Application
 * From: com.example.myapplication
 * Created by: bryanChuc
 * On: 6/25/2026
 * All rights reserved: 2026
 */

val players = mutableListOf<String>()
val playersRecords = mutableListOf<String>()

fun main () {

    while (true) {
        mostrarMenu()
        val option = readln().toInt()
        when (option) {
            1 -> registerPlayer()
            2 -> registerPoints()
            3 -> consultPlayer()
            4 -> showTournamentStadistics()
            5 -> {
                print("¿Está seguro de salir? (S/N): ")
                val confirmacion = readln().uppercase()
                if (confirmacion == "S") {
                    println("Saliendo del programa...")
                    return
                }
            }
            else -> println("Opción inválida. Por favor, seleccione una opción válida.")
        }
    }
}

fun mostrarMenu() {
    println("""
    ===== Sistema de Registro de Participantes del Torneo =====

        1. Registrar Participante
        2. Registrar Puntos
        3. Consultar Participante
        4. Mostrar estadísticas del torneo
        5. Finalizar el programa

    """)
}

fun registerPlayer () {

    println("===== Registra un participante =====")

    while (true) {
        println("Ingresa el nombre del participante a registrar")
        val playerName = readln()

        if (playerName.isBlank()) {
            println("El nombre del participante no puede estar vacío, por favor, ingresa un nombre válido")
            continue
        }

        if (isPlayerRegistered(playerName)) {
            println("""
                El participante: $playerName ya está registrado.
                Ingresa el nombre de otro participante
            """.trimIndent())
            continue
        }

        players.add(formatName(playerName))
        println("Participante con el nombre: $playerName agregado correctamente")
        break
    }

}
fun registerPoints() {
    println("===== Registrar puntos a un participante =====")

    var playerName : String

    while(true) {
        println("Ingresa el nombre del participante: ")
        playerName = readln()

        if (isPlayerRegistered(playerName)) break

        println("""
            El participante: $playerName no se encuentra registrado.
            Ingresa el nombre de algún participante que si esté registrado:
        """.trimIndent())

        for (player in players) {
            println("* $player")
        }

        continue
    }

    while (true) {

        println("Ingresa los puntos a registrar para el participante: $playerName")
        val playerPoints = readln().toDouble()

        if (playerPoints <= 0) {
            println("No se pueden registrar numeros negativos. Por favor vuelva a ingresar los puntos considerando que estos deben ser mayores a 0")
            continue
        }

        val formattedName = formatName(playerName)

        playersRecords.add("$formattedName:$playerPoints")
        break
    }
}

fun consultPlayer () {

    println("===== Consultar Participante =====")

    while (true) {
        println("Ingrese el nombre del participante a consultar")
        val playerName = readln()

        if (!isPlayerRegistered(playerName)) {
            println("El participante: $playerName no está registrado. Ingrese otro nombre")
            continue
        }

        var accumulatedPoints = 0.0
        for (playerRecord in playersRecords) {
            val (name, points) = playerRecord.split(":")
            if (isPlayerRegistered(name)) accumulatedPoints += points.toDouble()
        }

        println("""
            ====== Resultados del participante =======
            Nombre del participante:  $playerName
            Total de puntos acumulados: $accumulatedPoints
            Categoria Obtenida: ${getCategory(accumulatedPoints)}
        """.trimIndent())
        break

    }
}

fun showTournamentStadistics() {

    var totalPoints = 0.0
    val playersPointsAccumulated = mutableListOf<String>()

    for (player in playersRecords) {
        val (name, points) = player.split(":")
        totalPoints += points.toDouble()

        if (playersPointsAccumulated.none { it.startsWith("$name:") }) {
            playersPointsAccumulated.add("$name:$points")
            continue
        }

        val existingPoints = playersPointsAccumulated.find { it.startsWith(name) }?.split(":")[1]
        val updatedPoints = (existingPoints?.toDouble() ?: 0.0) + points.toDouble()

        playersPointsAccumulated.remove(playersPointsAccumulated.find { it.startsWith(name) })
        playersPointsAccumulated.add("$name:$updatedPoints")
    }

    var highestPlayerPoints = 0.0
    var lowestPlayerPoints = 0.0

    var highestPlayerName = ""
    var lowestPlayerName = ""

    var isFirst = false
    for (player in playersPointsAccumulated) {
        val (name, pointsStr) = player.split(":")
        val points = pointsStr.toDouble()

        if (!isFirst) {
            highestPlayerPoints = points
            highestPlayerName = name

            lowestPlayerPoints = points
            lowestPlayerName = name

            isFirst = true
            continue
        }

        if (points > highestPlayerPoints) {
            highestPlayerName = name
            highestPlayerPoints = points
        }
        if (points < lowestPlayerPoints) {
            lowestPlayerName = name
            lowestPlayerPoints = points
        }
    }

    println("""
        Cantidad total de participantes: ${players.size}

        Total de puntos acumulados en el torneo: $totalPoints

        Promedio de puntos por participante: ${ totalPoints / players.size }

        Participante con mayor cantidad de puntos: $highestPlayerName ($highestPlayerPoints)

        Participante con menor cantidad de puntos: $lowestPlayerName ($lowestPlayerPoints)
    """.trimIndent())
}

fun isPlayerRegistered(name: String) : Boolean {
   return players.contains(name.lowercase())
}

fun formatName(name: String) : String {
    return name.lowercase()
}

fun getCategory(points: Double): String {
    return if (points > 1000) {
        "Leyenda"
    } else if (points >= 500) {
        "Experto"
    } else if (points >= 200) {
        "Competidor"
    } else {
        "Novato"
    }
}