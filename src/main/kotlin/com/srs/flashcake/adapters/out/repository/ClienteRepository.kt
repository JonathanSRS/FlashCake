package com.srs.flashcake.adapters.out.repository

import com.srs.flashcake.application.core.domain.Cliente
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface ClienteRepository: JpaRepository<Cliente, UUID>