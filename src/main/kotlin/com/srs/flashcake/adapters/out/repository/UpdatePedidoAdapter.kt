package com.srs.flashcake.adapters.out.repository

import org.springframework.stereotype.Component

@Component
class UpdatePedidoAdapter(
    private val pedidoRepository: PedidoRepository
) {
}