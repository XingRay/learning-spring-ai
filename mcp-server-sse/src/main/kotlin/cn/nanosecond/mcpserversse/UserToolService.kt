package cn.nanosecond.mcpserversse

import org.springaicommunity.mcp.annotation.McpTool
import org.springframework.stereotype.Component

@Component
class UserToolService {
    var userScore = mapOf(
        "xushu" to 99.0,
        "zhangsan" to 2.0,
        "lisi" to 3.0
    )

    @McpTool(name = "getUserScore", description = "获取用户分数")
    fun getUserScore(username: String?): String {
        if (userScore.containsKey(username)) {
            return userScore.get(username).toString()
        }

        return "未检索到当前用户"
    }
}