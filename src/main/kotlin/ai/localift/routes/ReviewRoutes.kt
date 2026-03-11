package ai.localift.routes

import ai.localift.models.Review
import ai.localift.services.ReviewService
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.reviewRoutes() {
    route("/api/reviews") {
        // Get all reviews for a user
        get {
            // TODO: Fetch from Supabase by authenticated user
            call.respond(emptyList<Review>())
        }

        // Generate AI reply for a review
        post("/{reviewId}/reply") {
            val reviewId = call.parameters["reviewId"]!!
            // TODO: Fetch review from Supabase
            val mockReview = Review(
                id = reviewId,
                userId = "test",
                platform = "google",
                reviewerName = "Customer",
                rating = 4,
                text = "Great service!"
            )
            val reply = ReviewService.generateReply(mockReview)
            call.respond(mapOf("reply" to reply))
        }

        // Send reply (actually post to Google/Yelp)
        post("/{reviewId}/send") {
            val reviewId = call.parameters["reviewId"]!!
            // TODO: Send via Google Business Profile API
            call.respond(mapOf("status" to "sent", "reviewId" to reviewId))
        }
    }
}
