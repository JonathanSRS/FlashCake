package com.srs.flashcake.adapters.out.repository

import com.srs.flashcake.adapters.out.repository.entity.PedidoEntity
import org.springframework.data.jpa.repository.JpaRepository

interface PedidoRepository: JpaRepository<PedidoEntity, Long>