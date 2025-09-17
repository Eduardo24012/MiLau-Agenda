package com.example.milau

//Clase agenda
class Agenda {

    private val contactos = mutableListOf<Contacto>()

    fun agregarContacto(nombre: String, telefono: String) {
        contactos.add(Contacto(nombre,telefono))
        println("Contacto agregado correctamente")
    }

    fun mostrarTodosLosContactos() {
        if (contactos.isEmpty()) {
            println("No hay contactos en la agenda\n")
        } else {
            for (i in contactos.indices) {
                println("${i + 1}. Nombre: ${contactos[i].nombre} - Telefono: ${contactos[i].numero}")
            }
        }
    }

    fun buscarContacto(nombre: String): Contacto? {
        for (contacto in contactos) {
            if (contacto.nombre.equals(other = nombre, ignoreCase = true)) {
                return contacto
            }
        }
        return null
    }
}