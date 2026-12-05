package com.srs.flashcake.adapters.out.repository.entity

import com.srs.flashcake.application.core.domain.Pedido
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "pedidos")
class PedidoEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,
    val clienteId: UUID,
    val item: String,
    val quantidade: Integer,
    val detalhes: List<String>
) {
    fun toDomain() = Pedido(item, quantidade, detalhes)
}
