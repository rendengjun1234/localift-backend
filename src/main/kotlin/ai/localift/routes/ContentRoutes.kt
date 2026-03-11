package ai.localift.routes

import ai.localift.services.ContentService
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
data class ContentRequest(
    val businessName: String,
    val industry: String,
    val city: String
)

fun Route.contentRoutes() {
    route("/api/content") {
        post("/social") {
            val req = call.receive<ContentRequest>()
            val post = ContentService.generateSocialPost(req.businessName, req.industry, req.city)
            call.respond(mapOf("content" to post))
        }

        post("/blog") {
            val req = call.receive<ContentRequest>()
            val post = ContentService.generateBlogPost(req.businessName, req.industry, req.city)
            call.respond(mapOf("content" to post))
        }

        post("/google-post") {
            val req = call.receive<ContentRequest>()
            val post = ContentService.generateGooglePost(req.businessName, req.industry)
            call.respond(mapOf("content" to post))
        }
    }
}
