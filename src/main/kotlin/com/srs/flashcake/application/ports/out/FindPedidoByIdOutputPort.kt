package com.srs.flashcake.application.ports.out

import com.srs.flashcake.application.core.domain.Pedido

interface FindPedidoByIdOutputPort {
    fun find(id: Long): Pedido?
}