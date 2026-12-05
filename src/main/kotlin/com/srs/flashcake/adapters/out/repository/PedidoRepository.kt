package com.srs.flashcake.adapters.out.repository

import com.srs.flashcake.application.core.domain.Pedido
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PedidoRepository: JpaRepository<Pedido, String>