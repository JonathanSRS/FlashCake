package com.srs.flashcake.adapters.`in`.controller

import java.time.LocalDateTime

data class PedidoRequest(
    val item: String,
    val dataRetiradaPedido: LocalDateTime,
    val quantidade: Integer,
    val detalhes: List<String>
)
