package dev.byrt.survivalgames.cosmetic

import dev.byrt.survivalgames.player.data.Rank
import dev.byrt.survivalgames.text.Formatting
import dev.byrt.survivalgames.text.SG_FONT_TAG
import net.kyori.adventure.text.Component

enum class CosmeticObtainmentSource(val obtainmentSourceComponent: Component) {
    GENERIC_MACHINE(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><playercolour>Obtained from the cosmetic machine.")),
    EMOJI(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><#ffff00>Obtained by expressing yourself.")),
    NPC_SHOP(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><#03fcc2>Obtained by purchasing from a shop.")),
    HIDDEN(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><#ff3374>Who knows where you get this?")),
    MAX_RANK(Formatting.allTags.deserialize("$SG_FONT_TAG<!i>${Rank.ROYAL.rankHexTag}Obtained by completing a colossal task.")),
    ERROR(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><#ec1c24>Obtained by encountering... an error?"));
}