import scala.io.StdIn.readLine

case class Comic(id: Int, titulo: String, precio: Double, stock: Int)

object TiendaComics {

  var inventario: List[Comic] = List(
    Comic(1, "Spider-Man", 13.0, 5),
    Comic(2, "Batman", 15.0, 3),
    Comic(3, "One Piece", 20.0, 10)
  )

  var siguienteId: Int = 4

  def main(args: Array[String]): Unit = {
    var opcion = ""

    while (opcion != "5") {
      println("\n===== TIENDA DE COMICS =====")
      println("1. Ver inventario")
      println("2. Comprar comic")
      println("3. Agregar comic")
      println("4. Buscar comic")
      println("5. Salir")

      opcion = readLine("Elige una opción: ")

      opcion match {
        case "1" => mostrarInventario()
        case "2" => comprarComic()
        case "3" => agregarComic()
        case "4" => buscarComic()
        case "5" => println("¡Gracias por visitar la tienda!")
        case _   => println("Opción inválida")
      }
    }
  }

  def mostrarInventario(): Unit = {
    println("\n--- Inventario ---")
    if (inventario.isEmpty) {
      println("No hay comics disponibles")
    } else {
      inventario.foreach { c =>
        println(s"${c.id}. ${c.titulo} - ${c.precio} (Stock: ${c.stock})")
      }
    }
  }

  def comprarComic(): Unit = {
    println("\nEjemplo: si quieres comprar Spider-Man, escribe 1")
    println("IDs disponibles:")

    inventario.foreach(c => println(s"${c.id} -> ${c.titulo}"))

    val id = readLine("ID del comic a comprar: ").toInt

    var encontrado = false

    inventario = inventario.map { c =>
      if (c.id == id) {
        encontrado = true
        if (c.stock > 0) {
          println(s"Compraste: ${c.titulo} por ${c.precio}")
          c.copy(stock = c.stock - 1)
        } else {
          println("No hay stock disponible")
          c
        }
      } else c
    }

    if (!encontrado) println("Comic no encontrado")
  }

  def agregarComic(): Unit = {
    val titulo = readLine("Título: ")
    val precio = readLine("Precio: ").toDouble
    val stock = readLine("Stock: ").toInt

    val nuevo = Comic(siguienteId, titulo, precio, stock)
    inventario = inventario :+ nuevo
    siguienteId += 1

    println("Comic agregado correctamente")
  }

  def buscarComic(): Unit = {
    val texto = readLine("Buscar por título: ").toLowerCase

    val resultados = inventario.filter { c =>
      c.titulo.toLowerCase.contains(texto)
    }

    if (resultados.isEmpty) {
      println("No se encontraron resultados")
    } else {
      println("\nResultados:")
      resultados.foreach { c =>
        println(s"${c.id}. ${c.titulo} - ${c.precio}")
      }
    }
  }
}