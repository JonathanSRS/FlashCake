package com.srs.flashcake.adapters.`in`.controller

import com.srs.flashcake.application.core.domain.Pedido
import com.srs.flashcake.application.core.domain.enums.StatusPedido
import java.time.LocalDateTime

data class PedidoResponse(
    val id: Long,
    val item: String,
    val dataRetiradaPedido: LocalDateTime,
    var dataPedido: LocalDateTime,
    val quantidade: Integer,
    val detalhes: List<String>,
    var statusPedido: StatusPedido
){
    constructor(pedido: Pedido): this(
        pedido.id!!,
        pedido.item,
        pedido.dataRetiradaPedido,
        pedido.dataPedido!!,
        pedido.quantidade,
        pedido.detalhes,
        pedido.statusPedido!!
    )
}
