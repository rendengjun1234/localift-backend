package ai.localift.config

object AppConfig {
    val port: Int = System.getenv("PORT")?.toIntOrNull() ?: 8080
    val supabaseUrl: String = System.getenv("SUPABASE_URL") ?: "https://YOUR_PROJECT.supabase.co"
    val supabaseKey: String = System.getenv("SUPABASE_SERVICE_KEY") ?: ""
    val openaiKey: String = System.getenv("OPENAI_API_KEY") ?: ""
    val stripeKey: String = System.getenv("STRIPE_SECRET_KEY") ?: ""
    val stripeWebhookSecret: String = System.getenv("STRIPE_WEBHOOK_SECRET") ?: ""
    val googleClientId: String = System.getenv("GOOGLE_CLIENT_ID") ?: ""
    val googleClientSecret: String = System.getenv("GOOGLE_CLIENT_SECRET") ?: ""
}
