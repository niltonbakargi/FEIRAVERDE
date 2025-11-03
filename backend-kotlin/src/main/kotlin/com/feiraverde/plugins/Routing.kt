package com.feiraverde.plugins

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respond(mapOf("message" to "Bem-vindo ao FeiraVerde API!"))
        }
        get("/health") {
            call.respond(mapOf("status" to "healthy"))
        }
    }
}
