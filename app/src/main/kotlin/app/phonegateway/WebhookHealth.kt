package app.phonegateway

enum class WebhookHealth(val label: String) {
    UNSET("Non configuré"),
    MATCHES("Conforme"),
    CHANGED("Modifié"),
    CUSTOM("Manuel")
}

object WebhookHealth_ {
    fun of(current: String, provisioned: String): WebhookHealth = when {
        current.isEmpty() && provisioned.isEmpty() -> WebhookHealth.UNSET
        provisioned.isEmpty() -> WebhookHealth.CUSTOM
        current == provisioned -> WebhookHealth.MATCHES
        else -> WebhookHealth.CHANGED
    }

    fun overall(a: WebhookHealth, b: WebhookHealth): WebhookHealth = listOf(a, b).maxByOrNull { rank(it) } ?: WebhookHealth.UNSET

    private fun rank(h: WebhookHealth) = when (h) {
        WebhookHealth.MATCHES -> 0
        WebhookHealth.CUSTOM -> 1
        WebhookHealth.UNSET -> 2
        WebhookHealth.CHANGED -> 3
    }
}
