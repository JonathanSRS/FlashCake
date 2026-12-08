package com.srs.flashcake.application.core.domain

import com.srs.flashcake.application.core.domain.enums.StatusPedido
import java.time.LocalDateTime
import java.time.LocalDateTime.now

data class Pedido(
    val id: Long? = null,
    val item: String,
    val dataRetiradaPedido: LocalDateTime,
    var dataPedido: LocalDateTime? = now(),
    val quantidade: Integer,
    val detalhes: List<String>,
    var statusPedido: StatusPedido? = null
)
