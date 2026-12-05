package com.srs.flashcake.infra

import com.srs.flashcake.adapters.out.repository.UpdatePedidoAdapter
import com.srs.flashcake.application.core.usecase.UpdatePedidoUseCase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class UpdatePedidoInfra {

    @Bean
    fun updatePedido(
        updatePedidoAdapter: UpdatePedidoAdapter
    ) = UpdatePedidoUseCase(
//        updatePedidoAdapter
    )
}