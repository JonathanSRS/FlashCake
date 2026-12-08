package com.srs.flashcake.infra

import com.srs.flashcake.adapters.out.repository.InsertPedidoAdapter
import com.srs.flashcake.application.core.usecase.InsertPedidoUseCase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class InsertPedidoInfra {

    @Bean
    fun insertPedido(
        insertPedidoAdapter: InsertPedidoAdapter
    )= InsertPedidoUseCase(insertPedidoAdapter)
}