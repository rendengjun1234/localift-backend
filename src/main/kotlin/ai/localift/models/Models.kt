package ai.localift.models

import kotlinx.serialization.Serializable

@Serializable
data class AuditRequest(
    val businessName: String,
    val city: String,
    val email: String? = null
)

@Serializable
data class AuditResult(
    val id: String? = null,
    val businessName: String,
    val city: String,
    val overallScore: Int,
    val reviewScore: Double,
    val reviewCount: Int,
    val responseRate: Int,
    val googleRanking: String,
    val seoScore: Int,
    val issues: List<Issue>,
    val recommendations: List<Recommendation>,
    val competitors: List<Competitor>
)

@Serializable
data class Issue(
    val title: String,
    val description: String,
    val severity: String // high, medium, low
)

@Serializable
data class Recommendation(
    val title: String,
    val priority: String // HIGH, MEDIUM, LOW
)

@Serializable
data class Competitor(
    val name: String,
    val score: Int
)

@Serializable
data class Review(
    val id: String? = null,
    val userId: String,
    val platform: String, // google, yelp
    val reviewerName: String,
    val rating: Int,
    val text: String,
    val aiReply: String? = null,
    val replied: Boolean = false,
    val createdAt: String? = null
)

@Serializable
data class GeneratedSite(
    val id: String? = null,
    val userId: String,
    val businessName: String,
    val industry: String,
    val slug: String,
    val htmlContent: String,
    val published: Boolean = false
)

@Serializable
data class SocialPost(
    val id: String? = null,
    val userId: String,
    val platform: String,
    val content: String,
    val scheduledAt: String,
    val posted: Boolean = false
)
