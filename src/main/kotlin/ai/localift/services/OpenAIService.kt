package ai.localift.services

import ai.localift.config.AppConfig
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.json.*

object OpenAIService {
    private val client = HttpClient(CIO)
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun chatCompletion(systemPrompt: String, userPrompt: String, jsonMode: Boolean = false): String {
        val requestBody = buildJsonObject {
            put("model", "gpt-4o-mini")
            putJsonArray("messages") {
                addJsonObject {
                    put("role", "system")
                    put("content", systemPrompt)
                }
                addJsonObject {
                    put("role", "user")
                    put("content", userPrompt)
                }
            }
            if (jsonMode) {
                putJsonObject("response_format") {
                    put("type", "json_object")
                }
            }
            put("temperature", 0.7)
        }

        val response = client.post("https://api.openai.com/v1/chat/completions") {
            header(HttpHeaders.Authorization, "Bearer ${AppConfig.openaiKey}")
            contentType(ContentType.Application.Json)
            setBody(requestBody.toString())
        }
        
        val body = json.parseToJsonElement(response.bodyAsText())
        return body.jsonObject["choices"]!!
            .jsonArray[0]
            .jsonObject["message"]!!
            .jsonObject["content"]!!
            .jsonPrimitive.content
    }
}
