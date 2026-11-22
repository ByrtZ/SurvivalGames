package dev.byrt.survivalgames.item.rarity

import dev.byrt.survivalgames.text.GlyphLike
import dev.byrt.survivalgames.util.Keys
import org.bukkit.Color
import org.bukkit.NamespacedKey

enum class ItemRarity(val rarityName: String, override val rawGlyph: String, val colour: Color, val rarityColour: String, val tooltip: NamespacedKey? = null): GlyphLike {
    COMMON("Common", "\uF001", Color.fromRGB(255, 255, 255), "#ffffff", Keys.COMMON_TOOLTIP),
    UNCOMMON("Uncommon", "\uF002", Color.fromRGB(14, 209, 69), "#0ed145", Keys.UNCOMMON_TOOLTIP),
    RARE("Rare", "\uF003", Color.fromRGB(0, 168, 243), "#00a8f3", Keys.RARE_TOOLTIP),
    EPIC("Epic", "\uF004", Color.fromRGB(184, 61, 186), "#b83dba", Keys.EPIC_TOOLTIP),
    LEGENDARY("Legendary", "\uF005", Color.fromRGB(255, 127, 39), "#ff7f27", Keys.LEGENDARY_TOOLTIP),
    MYTHIC("Mythic", "\uF006", Color.fromRGB(255, 51, 116), "#ff3374", Keys.MYTHIC_TOOLTIP),
    SPECIAL("Special", "\uF007", Color.fromRGB(236, 28, 36), "#ec1c24"),
    UNREAL("Unreal", "\uF008", Color.fromRGB(134, 102, 230), "#8666e6"),
    TRANSCENDENT("Transcendent", "\uE004", Color.fromRGB(199, 10, 23), "#c70a17"),
    CELESTIAL("Celestial", "\uE005", Color.fromRGB(245, 186, 10), "#f5ba0a");
}