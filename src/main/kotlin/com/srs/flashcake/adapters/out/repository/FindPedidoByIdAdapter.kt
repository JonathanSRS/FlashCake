package com.srs.flashcake.adapters.out.repository

import com.srs.flashcake.application.core.domain.Pedido
import com.srs.flashcake.application.ports.out.FindPedidoByIdOutputPort
import org.springframework.stereotype.Component
import kotlin.jvm.optionals.getOrNull

@Component
class FindPedidoByIdAdapter(
    private val pedidoRepository: PedidoRepository
): FindPedidoByIdOutputPort {
    override fun find(id: Long): Pedido? =
        pedidoRepository.findById(id)
            .getOrNull()
            .let {
                return it?.toPedido()
            }
}