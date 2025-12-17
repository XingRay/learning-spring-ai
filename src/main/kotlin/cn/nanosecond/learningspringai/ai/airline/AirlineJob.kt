package cn.nanosecond.learningspringai.ai.airline

data class AirlineJob(
    val jobType: JobType,
    val keyInfos: Map<String, String>
)