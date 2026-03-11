package ai.localift.services

import ai.localift.models.GeneratedSite
import kotlinx.serialization.json.*

object SiteService {
    
    /**
     * Generate a complete website for a business using AI
     */
    suspend fun generateSite(
        businessName: String,
        industry: String,
        city: String,
        services: List<String>,
        tagline: String? = null
    ): String {
        val prompt = """
            Generate a complete, modern, mobile-responsive single-page website HTML for:
            
            Business: $businessName
            Industry: $industry
            Location: $city
            Services: ${services.joinToString(", ")}
            ${tagline?.let { "Tagline: $it" } ?: ""}
            
            Include these sections:
            1. Hero with business name, tagline, and CTA "Book Now" button
            2. Services section with cards
            3. About section
            4. Reviews/testimonials section (generate 3 realistic fake reviews)
            5. Contact section with address, phone placeholder, and a contact form
            6. Footer
            
            Style: Modern, clean, professional. Use Tailwind CSS via CDN.
            Color scheme: Based on the industry (beauty=pink/rose, home services=blue/navy, restaurant=warm/amber).
            
            Return ONLY the complete HTML. No explanation.
        """.trimIndent()

        return OpenAIService.chatCompletion(
            systemPrompt = "You are a web designer. Generate complete, beautiful HTML websites.",
            userPrompt = prompt
        )
    }
}
