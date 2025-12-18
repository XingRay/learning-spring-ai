package cn.nanosecond.mcpserversse

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class McpServerSseApplication

fun main(args: Array<String>) {
    runApplication<McpServerSseApplication>(*args)
}
