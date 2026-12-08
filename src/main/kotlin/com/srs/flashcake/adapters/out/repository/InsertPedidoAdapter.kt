package com.srs.flashcake.adapters.out.repository

import com.srs.flashcake.adapters.out.repository.entity.PedidoEntity
import com.srs.flashcake.application.core.domain.Pedido
import com.srs.flashcake.application.ports.out.InsertPedidoOutputPort
import org.springframework.stereotype.Component

@Component
class InsertPedidoAdapter(
    private val pedidoRepository: PedidoRepository
): InsertPedidoOutputPort {
    override fun insert(pedido: Pedido) {
        pedidoRepository.save(PedidoEntity(pedido))
    }

}