package com.srs.flashcake.application.core.domain

data class Pedido(
    val id: String,
    val item: String,
    val quantidade: Integer,
    val detalhe: List<String>,
    val statusPedido: String
)
