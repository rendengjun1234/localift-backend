package ai.localift.routes

import ai.localift.services.SiteService
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
data class SiteRequest(
    val businessName: String,
    val industry: String,
    val city: String,
    val services: List<String>,
    val tagline: String? = null
)

fun Route.siteRoutes() {
    route("/api/sites") {
        // Generate a new site
        post("/generate") {
            val request = call.receive<SiteRequest>()
            val html = SiteService.generateSite(
                businessName = request.businessName,
                industry = request.industry,
                city = request.city,
                services = request.services,
                tagline = request.tagline
            )
            // TODO: Save to Supabase, generate slug, deploy
            call.respond(mapOf("html" to html, "slug" to request.businessName.lowercase().replace(" ", "-")))
        }

        // Serve published site
        get("/{slug}") {
            val slug = call.parameters["slug"]!!
            // TODO: Fetch from Supabase and serve HTML
            call.respondText("Site not found: $slug")
        }
    }
}
