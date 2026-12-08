package com.srs.flashcake.adapters.`in`.controller

import com.srs.flashcake.application.core.domain.Cliente
import com.srs.flashcake.application.core.domain.Pedido
import com.srs.flashcake.application.ports.`in`.DeletePedidoByIdInputPort
import com.srs.flashcake.application.ports.`in`.FindPedidoByIdInputPort
import com.srs.flashcake.application.ports.`in`.InsertPedidoInputPort
import com.srs.flashcake.application.ports.`in`.UpdatePedidoInputPort
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/pedidos")
class PedidoController(
    private val deletePedidoByIdInputPort: DeletePedidoByIdInputPort,
    private val insertPedidoInputPort: InsertPedidoInputPort,
    private val findPedidoByIdInputPort: FindPedidoByIdInputPort
) {
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    fun  findById(@PathVariable id: Long): PedidoResponse{
        val pedido = findPedidoByIdInputPort.find(id)
        return PedidoResponse(pedido)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun insert(@Valid @RequestBody pedidoRequest: PedidoRequest){
        with(pedidoRequest){
            val pedido = Pedido(item = item,
                quantidade =  quantidade,
                dataRetiradaPedido = dataRetiradaPedido,
                detalhes = detalhes)
            insertPedidoInputPort.insert(pedido)
        }

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long){
        deletePedidoByIdInputPort.delete(id)
    }
}