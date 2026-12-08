package com.srs.flashcake.application.ports.out

import com.srs.flashcake.application.core.domain.Pedido

interface InsertPedidoOutputPort {
    fun insert(pedido: Pedido)
}