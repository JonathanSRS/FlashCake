package com.srs.flashcake

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class FlashcakeApplication

fun main(args: Array<String>) {
	runApplication<FlashcakeApplication>(*args)
}
