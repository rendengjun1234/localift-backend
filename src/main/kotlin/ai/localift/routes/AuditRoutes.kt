package ai.localift.routes

import ai.localift.models.*
import ai.localift.services.OpenAIService
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.json.Json

fun Route.auditRoutes() {
    route("/api/audit") {
        post {
            val request = call.receive<AuditRequest>()
            
            val result = OpenAIService.chatCompletion(
                systemPrompt = """You are a local business marketing analyst. Return JSON only.""",
                userPrompt = """
                    Analyze this business and generate a realistic audit report.
                    Business: ${request.businessName} in ${request.city}
                    
                    Return this exact JSON structure:
                    {
                        "overallScore": (number 35-82),
                        "reviewScore": (number 2.8-4.7),
                        "reviewCount": (number 12-180),
                        "responseRate": (number 5-45),
                        "googleRanking": "Page 2" or "Page 3",
                        "seoScore": (number 30-70),
                        "issues": [{"title": "...", "description": "...", "severity": "high|medium|low"}],
                        "recommendations": [{"title": "...", "priority": "HIGH|MEDIUM|LOW"}],
                        "competitors": [{"name": "...", "score": number}]
                    }
                    Generate 4 issues, 5 recommendations, and 3 competitors with local-sounding names for ${request.city}.
                """.trimIndent(),
                jsonMode = true
            )

            // TODO: Save to Supabase audit_results table
            
            call.respondText(result, io.ktor.http.ContentType.Application.Json)
        }
    }
}
