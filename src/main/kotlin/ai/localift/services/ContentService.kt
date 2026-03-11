package ai.localift.services

object ContentService {

    suspend fun generateSocialPost(businessName: String, industry: String, city: String): String {
        return OpenAIService.chatCompletion(
            systemPrompt = "You write engaging social media posts for local businesses. Keep it under 200 characters. Include 2-3 relevant emojis. No hashtags.",
            userPrompt = "Write a Facebook/Instagram post for $businessName, a $industry business in $city. Make it engaging and local."
        )
    }

    suspend fun generateBlogPost(businessName: String, industry: String, city: String): String {
        return OpenAIService.chatCompletion(
            systemPrompt = "You write SEO-optimized blog posts for local businesses. Write in a helpful, authoritative tone. Include local references.",
            userPrompt = """
                Write a 500-word SEO blog post for $businessName ($industry in $city).
                Topic: Choose a relevant topic that would help them rank on Google.
                Format: Markdown with H2 subheadings.
                Include the city name naturally 3-4 times for local SEO.
            """.trimIndent()
        )
    }

    suspend fun generateGooglePost(businessName: String, industry: String): String {
        return OpenAIService.chatCompletion(
            systemPrompt = "You write Google Business Profile posts. Keep it under 300 characters. Professional but friendly.",
            userPrompt = "Write a Google Business post for $businessName ($industry). Highlight a service, promotion, or seasonal tip."
        )
    }
}
