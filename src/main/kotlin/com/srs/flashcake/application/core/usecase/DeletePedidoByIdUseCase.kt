package com.srs.flashcake.application.core.usecase

import com.srs.flashcake.application.ports.`in`.DeletePedidoByIdInputPort
import com.srs.flashcake.application.ports.out.DeletePedidoByIdOutputPort

class DeletePedidoByIdUseCase(
    private val deletePedidoByIdOutputPort: DeletePedidoByIdOutputPort
): DeletePedidoByIdInputPort {
    override fun delete(id: String){
        deletePedidoByIdOutputPort.delete(id)
    }
}