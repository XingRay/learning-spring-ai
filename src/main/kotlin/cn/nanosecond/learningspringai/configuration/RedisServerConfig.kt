package cn.nanosecond.learningspringai.configuration

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Configuration

@Configuration
class RedisServerConfig {

    @Value("\${redis.host}")
    lateinit var host: String

    @Value("\${redis.port}")
    var port: Int = 0

    @Value("\${redis.username}")
    lateinit var username: String

    @Value("\${redis.password}")
    lateinit var password: String
}