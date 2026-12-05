package com.srs.flashcake.adapters.`in`.controller

import com.srs.flashcake.application.ports.`in`.DeletePedidoByIdInputPort
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/pedidos")
class PedidoController(
    private val deletePedidoByIdInputPort: DeletePedidoByIdInputPort
) {

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun update(){

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: String){
        deletePedidoByIdInputPort.delete(id)
    }
}