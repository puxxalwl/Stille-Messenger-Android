package com.stille.messenger.ui

import com.stille.messenger.ui.screens.ReactionEmojiCategory
import com.stille.messenger.ui.screens.reactionEmojiCodepoints
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReactionEmojiTest {
    @Test fun includesModernEmojiAcrossUnicodeBlocks() {
        val all = reactionEmojiCodepoints(ReactionEmojiCategory.ALL).toSet()
        assertTrue(0x1F600 in all) // grinning face
        assertTrue(0x1F44D in all) // thumbs up
        assertTrue(0x1F9D1 in all) // adult
        assertTrue(0x2764 in all) // heart
        assertTrue(0x231A in all) // watch
    }

    @Test fun filtersOutModifiersAndStandaloneFlagIndicators() {
        val all = reactionEmojiCodepoints(ReactionEmojiCategory.ALL)
        assertFalse(0x1F3FB in all)
        assertFalse(0x1F1FA in all)
    }

    @Test fun searchMatchesUnicodeEmojiNameWithoutChangingCategory() {
        val result = reactionEmojiCodepoints(ReactionEmojiCategory.ALL, "grinning face")
        assertTrue(0x1F600 in result)
        assertTrue(result.isNotEmpty())
        assertTrue(result.all { Character.getName(it)?.contains("GRINNING FACE") == true })
    }

    @Test fun categoryLimitsEmojiResults() {
        assertTrue(0x1F600 in reactionEmojiCodepoints(ReactionEmojiCategory.SMILEYS))
        assertFalse(0x1F600 in reactionEmojiCodepoints(ReactionEmojiCategory.FOOD))
    }
}
