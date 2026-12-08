package com.srs.flashcake.infra

import com.srs.flashcake.adapters.out.repository.FindPedidoByIdAdapter
import com.srs.flashcake.application.core.usecase.FindPedidoByIdUseCase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class FindPedidoByIdInfra {
    @Bean
    fun findPedido(
        pedidoByIdAdapter: FindPedidoByIdAdapter
    ) = FindPedidoByIdUseCase(pedidoByIdAdapter)
}