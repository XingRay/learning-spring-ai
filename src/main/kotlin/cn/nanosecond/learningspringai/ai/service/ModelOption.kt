package cn.nanosecond.learningspringai.ai.service

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty


data class ModelOption @JsonCreator constructor(

    @field:JsonProperty("platform")
    @param:JsonProperty("platform")
    val platform: AiPlatform,

    @field:JsonProperty("model_name")
    @param:JsonProperty("model_name")
    val modelName: String,

    @field:JsonProperty("temperature")
    @param:JsonProperty("temperature")
    val temperature: Double,
)