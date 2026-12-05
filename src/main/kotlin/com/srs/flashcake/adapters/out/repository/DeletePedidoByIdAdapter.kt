package com.srs.flashcake.adapters.out.repository

import com.srs.flashcake.application.ports.out.DeletePedidoByIdOutputPort
import org.springframework.stereotype.Component

@Component
class DeletePedidoByIdAdapter(
    private val pedidoRepository: PedidoRepository
): DeletePedidoByIdOutputPort {
    override fun delete(id: String) {
        pedidoRepository.deleteById(id)
    }
}