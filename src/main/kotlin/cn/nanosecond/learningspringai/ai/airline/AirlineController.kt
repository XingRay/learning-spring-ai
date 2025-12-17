package cn.nanosecond.learningspringai.ai.airline

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.entity
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Flux
import reactor.core.publisher.Sinks

@RestController
@RequestMapping("/api/ai/airline")
class AirlineController(
    private val planningChatClient: ChatClient,
    private val botChatClient: ChatClient,
) {

    // 任务规划
    @GetMapping(value = ["/chat-stream"], produces = ["text/stream;charset=UTF8"])
    fun stream(
        @RequestParam(value = "message") message: String
    ): Flux<String> {
        println("================= stream ==================")
        val sink = Sinks.many().unicast().onBackpressureBuffer<String>()

        sink.tryEmitNext("正在计划任务...</br>");

        Thread {
            println("================= stream Thread ==================")
            val job = planningChatClient.prompt()
                .advisors { spec ->
                    spec.param(ChatMemory.CONVERSATION_ID, "100")
                }.user(message).call().entity<AirlineJob>()

            when (job.jobType) {
                JobType.QUERY -> {
                    println(job)
                    sink.tryEmitNext("查询预定信息")
                }

                JobType.CANCEL -> {
                    println(job)
                    if (job.keyInfos.isEmpty()) {
                        sink.tryEmitNext("请输入姓名和订单号")
                    } else {
                        sink.tryEmitNext("退票成功")
                    }
                }

                JobType.OTHER -> {
                    botChatClient.prompt()
                        .advisors { spec ->
                            spec.param(ChatMemory.CONVERSATION_ID, "101")
                        }
                        .user(message).stream().content()
                        .doOnNext { sink.tryEmitNext(it) }
                        .doOnComplete { sink.tryEmitComplete() }
                        .subscribe()
                }
            }
            println("================= stream Thread end ==================")
        }.start()

        return sink.asFlux()
    }
}