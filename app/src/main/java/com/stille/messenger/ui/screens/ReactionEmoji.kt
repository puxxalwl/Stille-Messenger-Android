package com.stille.messenger.ui.screens

/** Unicode blocks used by the core's single-codepoint reaction API. */
enum class ReactionEmojiCategory(val titleEn: String, val titleRu: String, val ranges: List<IntRange>) {
    ALL("All", "Все", listOf(0x00A9..0x00AE, 0x203C..0x3299, 0x1F000..0x1FAFF, 0x1FAE0..0x1FAFF)),
    SMILEYS("Smileys", "Смайлы", listOf(0x1F300..0x1F64F, 0x1F910..0x1F92F, 0x1F970..0x1F97F, 0x1F9D0..0x1F9E6)),
    PEOPLE("People", "Люди", listOf(0x1F440..0x1F450, 0x1F466..0x1F487, 0x1F590..0x1F596, 0x1F90C..0x1F9CF, 0x1FAF0..0x1FAF8)),
    ANIMALS("Animals", "Животные", listOf(0x1F400..0x1F43F, 0x1F980..0x1F9AE, 0x1F9B0..0x1F9B3)),
    FOOD("Food", "Еда", listOf(0x1F32D..0x1F37F, 0x1F950..0x1F96B, 0x1FAD0..0x1FADF)),
    ACTIVITIES("Activities", "Занятия", listOf(0x1F3A0..0x1F3FF, 0x1F947..0x1F94F, 0x1F9E0..0x1F9FF)),
    TRAVEL("Travel", "Путешествия", listOf(0x1F680..0x1F6FF, 0x1F30D..0x1F32C, 0x1F3D6..0x1F3DF)),
    OBJECTS("Objects", "Предметы", listOf(0x1F4A0..0x1F4FF, 0x1F500..0x1F5FF, 0x1FA70..0x1FAFF)),
    SYMBOLS("Symbols", "Символы", listOf(0x00A9..0x00AE, 0x203C..0x3299));
}

private val recentEmojiNames = mapOf(
    0x1FAE0 to "MELTING FACE",
    0x1FAE1 to "SALUTING FACE",
    0x1FAE2 to "FACE WITH OPEN EYES AND HAND OVER MOUTH",
    0x1FAE3 to "DOTTED LINE FACE",
    0x1FAE4 to "FACE WITH DIAGONAL MOUTH",
    0x1FAE5 to "FACE HOLDING BACK TEARS",
    0x1FAE7 to "BUBBLES",
    0x1FAE8 to "SHAKING FACE"
)

/** Return assigned Unicode symbol characters accepted by the core reaction API. */
internal fun reactionEmojiCodepoints(category: ReactionEmojiCategory, query: String = ""): List<Int> {
    val needle = query.trim().lowercase()
    return category.ranges.asSequence()
        .flatMap { it.asSequence() }
        .distinct()
        .filter { cp ->
            val name = Character.getName(cp) ?: recentEmojiNames[cp] ?: return@filter false
            val type = Character.getType(cp)
            (type == Character.OTHER_SYMBOL.toInt() || type == Character.MODIFIER_SYMBOL.toInt() || cp in recentEmojiNames) &&
                !name.contains("REGIONAL INDICATOR") &&
                !name.contains("EMOJI MODIFIER")
        }
        .filter { cp ->
            needle.isEmpty() || (Character.getName(cp) ?: recentEmojiNames[cp])?.lowercase()?.contains(needle) == true
        }
        .toList()
}
