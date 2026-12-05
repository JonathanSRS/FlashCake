package com.srs.flashcake.infra

import com.srs.flashcake.adapters.out.repository.DeletePedidoByIdAdapter
import com.srs.flashcake.application.core.usecase.DeletePedidoByIdUseCase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class DeletePedidoInfra {
    @Bean
    fun deletePedido(
        deletePedidoByIdAdapter: DeletePedidoByIdAdapter
    ) = DeletePedidoByIdUseCase(deletePedidoByIdAdapter)
}