package app.phonegateway

import org.junit.Assert.*
import org.junit.Test

class WebhookHealthTest {
    @Test fun emptyEverywhereIsUnset() {
        assertEquals(WebhookHealth.UNSET, WebhookHealth_.of("", ""))
    }

    @Test fun sameAsTheServerValueMatches() {
        assertEquals(WebhookHealth.MATCHES, WebhookHealth_.of("https://a/x?k=1", "https://a/x?k=1"))
    }

    @Test fun editedOrEmptiedValueIsChanged() {
        assertEquals(WebhookHealth.CHANGED, WebhookHealth_.of("https://a/x?k=2", "https://a/x?k=1"))
        assertEquals(WebhookHealth.CHANGED, WebhookHealth_.of("", "https://a/x?k=1"))
    }

    @Test fun valueWithoutServerReferenceIsManual() {
        assertEquals(WebhookHealth.CUSTOM, WebhookHealth_.of("https://a/x", ""))
    }

    @Test fun overallShowsTheWorstOfTheTwo() {
        assertEquals(WebhookHealth.CHANGED, WebhookHealth_.overall(WebhookHealth.MATCHES, WebhookHealth.CHANGED))
        assertEquals(WebhookHealth.MATCHES, WebhookHealth_.overall(WebhookHealth.MATCHES, WebhookHealth.MATCHES))
        assertEquals(WebhookHealth.UNSET, WebhookHealth_.overall(WebhookHealth.CUSTOM, WebhookHealth.UNSET))
    }
}
