package com.srs.flashcake.adapters.out.repository.entity

import com.srs.flashcake.application.core.domain.Pedido
import com.srs.flashcake.application.core.domain.enums.StatusPedido
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.time.LocalDateTime.now

@Entity
@Table(name = "pedidos")
class PedidoEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: Long? = null,
    val dataRetiradaPedido: LocalDateTime,
    var dataPedido: LocalDateTime? = now(),
    val item: String,
    val quantidade: Integer,
    val detalhes: List<String>,
    val statusPedido: StatusPedido? = null
) {
    constructor(pedido: Pedido): this(
        pedido.id,
        pedido.dataRetiradaPedido,
        pedido.dataPedido,
        pedido.item,
        pedido.quantidade,
        pedido.detalhes,
        pedido.statusPedido
    )

    fun toPedido() = Pedido(
        id, item, dataRetiradaPedido, dataPedido, quantidade, detalhes, statusPedido
    )
}
