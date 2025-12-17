package cn.nanosecond.learningspringai.ai.tool

data class CancelRequest(
    val ticketNumber: String,
    val name: String,
)