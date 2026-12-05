package com.srs.flashcake.application.core.domain

data class Cliente(
    val id: String? = null,
    val nome: String,
    var pedido: Pedido? = null
)
