package com.pulseloop.coach.summaries

import com.pulseloop.coach.context.CoachLanguage
import org.junit.Assert.assertEquals
import org.junit.Test

class SummaryLanguageSignatureTest {
    @Test fun defaultPortugueseLanguageIsIncludedInTheSignature() {
        // The repository's default strings.xml declares Portuguese as the app language.
        assertEquals("Portuguese", CoachLanguage.languageName())
        assertEquals(
            "\n\nWrite all replies in Portuguese — the user's app language — even though these instructions and the data you receive are in English. Keep numbers, units and proper names as they are.",
            CoachLanguage.directive(),
        )
        assertEquals("|lang=Portuguese", CoachSummaryContextBuilder.languageSuffix(CoachLanguage.languageName()))
    }

    @Test fun languageRoundTripsThroughTheSignature() {
        val sig = "1200|·|30" + CoachSummaryContextBuilder.languageSuffix("Russian")
        assertEquals("Russian", CoachSummaryContextBuilder.languageOf(sig))
        assertEquals("", CoachSummaryContextBuilder.languageOf("1200|·|30"))
    }
}
