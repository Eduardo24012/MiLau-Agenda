package com.example.milau

fun main()
{
    val agenda = Agenda();
    while (true){
        println("---- Mi Agenda ----");
        println("1. Añnadir nuevo contacto");
        println("2. Mostrar todos los contactos");
        println("3. Buscar contacto");
        println("4. Salir");
        println("Elige una opcion: ");
        opcion = readLine()
        when(opcion){
            "1" -> {
                print("Ingresa el nombre: ")
                val nombre = readLine()?: ""
                println("Ingresa el telefono: ")
                val telefono = readLine()?: ""
                agenda.agregarContacto(nombre, telefono)
            }
            "2" -> {
                agenda.mostrarTodosLosContactos()
            }
            "3" -> {
                print("Ingresa el nombre a buscar")
                val nombreBuscra = readLine().orEmpty();
                val contacto = agenda.buscarContacto(nombreBuscar)
                if(contacto !=null){
                    println("Contacto encontrado: ");
                    println("Nombre: ${contacto.nombre}");
                    println("Telefono: ${contacto.telefono}");
               }else{
                   println("No se encontro el contacto: ")
               }

            }
            "4" -> {
                println("Saliendo...")
                break
            }
            else -> {
                println("Opcion no valida")
            }
       }
    }
}