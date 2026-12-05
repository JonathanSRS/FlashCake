package com.srs.flashcake.application.core.usecase

import com.srs.flashcake.application.core.domain.Pedido

class UpdatePedidoUseCase {
    fun update(pedido: Pedido){
        if(pedido.id == null) throw IllegalArgumentException(" Pedido não encontrado")
    }
}