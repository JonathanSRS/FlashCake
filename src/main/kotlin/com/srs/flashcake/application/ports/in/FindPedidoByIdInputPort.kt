package com.srs.flashcake.application.ports.`in`

import com.srs.flashcake.application.core.domain.Pedido

interface FindPedidoByIdInputPort {
    fun find(id: Long): Pedido
}