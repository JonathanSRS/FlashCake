package com.srs.flashcake.application.core.usecase

import com.srs.flashcake.application.core.domain.Pedido
import com.srs.flashcake.application.core.exceptions.ObjectNotFoundException
import com.srs.flashcake.application.ports.`in`.FindPedidoByIdInputPort
import com.srs.flashcake.application.ports.out.FindPedidoByIdOutputPort

class FindPedidoByIdUseCase(
    private val findPedidoByIdOutputPort: FindPedidoByIdOutputPort
): FindPedidoByIdInputPort {

    override fun find(id: Long): Pedido =
        findPedidoByIdOutputPort.find(id)?: throw ObjectNotFoundException("Pedido não encotrado")
}