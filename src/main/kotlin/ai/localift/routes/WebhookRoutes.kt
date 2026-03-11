package ai.localift.routes

import ai.localift.config.AppConfig
import com.stripe.model.Event
import com.stripe.net.Webhook
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Route.webhookRoutes() {
    route("/api/webhooks") {
        post("/stripe") {
            val payload = call.receiveText()
            val sigHeader = call.request.headers["Stripe-Signature"] ?: ""

            try {
                val event = Webhook.constructEvent(payload, sigHeader, AppConfig.stripeWebhookSecret)

                when (event.type) {
                    "checkout.session.completed" -> {
                        // TODO: Update user plan in Supabase
                        println("Payment completed: ${event.id}")
                    }
                    "customer.subscription.deleted" -> {
                        // TODO: Downgrade user plan
                        println("Subscription cancelled: ${event.id}")
                    }
                }

                call.respond(mapOf("received" to true))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
            }
        }
    }
}
