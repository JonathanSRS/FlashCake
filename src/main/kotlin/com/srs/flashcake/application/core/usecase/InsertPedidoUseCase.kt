package com.srs.flashcake.application.core.usecase

import com.srs.flashcake.application.core.domain.Pedido
import com.srs.flashcake.application.core.domain.enums.StatusPedido
import com.srs.flashcake.application.ports.`in`.InsertPedidoInputPort
import com.srs.flashcake.application.ports.out.InsertPedidoOutputPort

class InsertPedidoUseCase(
    private val insertPedidoOutputPort: InsertPedidoOutputPort
): InsertPedidoInputPort {
    override fun insert(pedido: Pedido) {
        pedido.apply {
            statusPedido = StatusPedido.REALIZADO
        }.let {
            insertPedidoOutputPort.insert(pedido)
        }
    }

}