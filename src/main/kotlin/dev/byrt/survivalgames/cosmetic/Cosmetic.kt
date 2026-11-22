package dev.byrt.survivalgames.cosmetic

import dev.byrt.survivalgames.item.rarity.ItemRarity
import dev.byrt.survivalgames.item.type.ItemType
import dev.byrt.survivalgames.text.Formatting
import dev.byrt.survivalgames.text.SG_FONT_TAG
import net.kyori.adventure.text.Component

enum class Cosmetic(val cosmeticName: String, val cosmeticId: String, val cosmeticLore: Component, val cosmeticObtainment: CosmeticObtainmentSource, val cosmeticType: ItemType, val cosmeticModel: String, val cosmeticRarity: ItemRarity, val isColorable: Boolean = false, val isHidden: Boolean = false) {
    INVALID_COSMETIC(
        "Invalid",
        "sg.cosmetic.invalid",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>How did you get this?"),
        CosmeticObtainmentSource.ERROR,
        ItemType.ACCESSORY,
        "barrier",
        ItemRarity.SPECIAL
    ),

    // Common
    HAT_GRAVESTONE(
        "Gravestone",
        "sg.cosmetic.hat.gravestone",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>You are die."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "gravestone_point",
        ItemRarity.COMMON
    ),
    HAT_CONDIMENTS(
        "Condiments",
        "sg.cosmetic.hat.condiments",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Pick your favourite!"),
        CosmeticObtainmentSource.NPC_SHOP,
        ItemType.HAT,
        "condiments",
        ItemRarity.COMMON
    ),
    HAT_MAIL_BOX(
        "Mail Box",
        "sg.cosmetic.hat.mail_box",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>You've got mail."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "mail_box",
        ItemRarity.COMMON
    ),
    HAT_SOLDIER_HELMET(
        "Soldier Helmet",
        "sg.cosmetic.hat.soldier_helmet",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Safety first!"),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "soldier_helmet",
        ItemRarity.COMMON
    ),
    HAT_CONE(
        "Traffic Cone",
        "sg.cosmetic.hat.cone",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Stay back."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "cone",
        ItemRarity.COMMON
    ),

    // Uncommon
    HAT_PLUSH_ALYSSA(
        "Plushie (Alyssa)",
        "sg.cosmetic.hat.plushie_alyssa",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Help! I'm a marketable plushie."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "alyssa",
        ItemRarity.UNCOMMON
    ),
    HAT_PLUSH_AUSTIN(
        "Plushie (Austin)",
        "sg.cosmetic.hat.plushie_austin",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Help! I'm a marketable plushie."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "austin",
        ItemRarity.UNCOMMON
    ),
    HAT_PLUSH_BYRT(
        "Plushie (Byrt)",
        "sg.cosmetic.hat.plushie_byrt",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Help! I'm a marketable plushie."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "byrt",
        ItemRarity.UNCOMMON
    ),
    HAT_PLUSH_FLAMEY(
        "Plushie (Flamey)",
        "sg.cosmetic.hat.plushie_flamey",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Help! I'm a marketable plushie."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "flamey",
        ItemRarity.UNCOMMON
    ),
    HAT_PLUSH_MASKY(
        "Plushie (Masky)",
        "sg.cosmetic.hat.plushie_masky",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Help! I'm a marketable plushie."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "masky",
        ItemRarity.UNCOMMON
    ),
    HAT_PLUSH_LUCY(
        "Plushie (Lucy)",
        "sg.cosmetic.hat.plushie_lucy",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Help! I'm a marketable plushie."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "lucy",
        ItemRarity.UNCOMMON
    ),
    HAT_PLUSH_OBBISEUS(
        "Plushie (Obbiseus)",
        "sg.cosmetic.hat.plushie_obbiseus",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Help! I'm a marketable plushie."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "obbi",
        ItemRarity.UNCOMMON
    ),
    HAT_MOUSTACHE(
        "Stylish Stache",
        "sg.cosmetic.hat.moustache",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>How sophisticated of you!"),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "moustache",
        ItemRarity.UNCOMMON
    ),
    HAT_TOP_HAT(
        "Top Hat",
        "sg.cosmetic.hat.top_hat",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>*tips top hat*"),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "tophat",
        ItemRarity.UNCOMMON
    ),

    // Rare
    HAT_EMOJI_EXPLODE(
        "Emoji (Explode)",
        "sg.cosmetic.hat.emoji_explode",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>MIND. BLOWN."),
        CosmeticObtainmentSource.EMOJI,
        ItemType.HAT,
        "explode_emoji",
        ItemRarity.RARE
    ),
    HAT_EMOJI_FLUSHED(
        "Emoji (Flushed)",
        "sg.cosmetic.hat.emoji_flushed",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>:point_right: :point_left:"),
        CosmeticObtainmentSource.EMOJI,
        ItemType.HAT,
        "flooshed_emoji",
        ItemRarity.RARE
    ),
    HAT_EMOJI_NERD(
        "Emoji (Nerd)",
        "sg.cosmetic.hat.emoji_nerd",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Erm, actually..."),
        CosmeticObtainmentSource.EMOJI,
        ItemType.HAT,
        "nerd_emoji",
        ItemRarity.RARE
    ),
    HAT_EMOJI_THINKING(
        "Emoji (Thinking)",
        "sg.cosmetic.hat.emoji_thinking",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Let me get back to you on that."),
        CosmeticObtainmentSource.EMOJI,
        ItemType.HAT,
        "thinking_emoji",
        ItemRarity.RARE
    ),
    HAT_DEMON_HORNS(
        "Demon Horns",
        "sg.cosmetic.hat.demon_horns",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>You can call me... <red>Mephisto<gray>."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "demon_horns",
        ItemRarity.RARE
    ),
    HAT_HEISENBERG(
        "Heisenberg",
        "sg.cosmetic.hat.heisenberg",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>I am the one who Survives the Game."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "heisenberg_hat",
        ItemRarity.RARE
    ),
    HAT_AVALON(
        "Goggles of Science",
        "sg.cosmetic.hat.avalon",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>One man, devilishly handsome, impossibly statuesque... The only hope."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "avalon_headpiece",
        ItemRarity.RARE
    ),
    HAT_TURTLE(
        "Timmy",
        "sg.cosmetic.hat.turtle",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Save the turtles!"),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "turtle_hat",
        ItemRarity.RARE
    ),

    // Epic
    HAT_TURTLE_SURFING(
        "Timmy (Surfer)",
        "sg.cosmetic.hat.turtle.surfing",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Catch a wave."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "turtle_hat_surfing",
        ItemRarity.EPIC
    ),
    HAT_TURTLE_WINGED(
        "Timmy (Wingman)",
        "sg.cosmetic.hat.turtle.winged",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Feeling the breeze on its shell."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "turtle_hat_wingman",
        ItemRarity.EPIC
    ),
    HAT_POTATO_MINE(
        "Potato Mine",
        "sg.cosmetic.hat.potato_mine",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>SPUD-OW!"),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "potato_mine",
        ItemRarity.EPIC
    ),
    HAT_TRAFFIC_LIGHT(
        "Traffic Light",
        "sg.cosmetic.hat.traffic_light",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Don't run it, when it's red."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "traffic_light",
        ItemRarity.EPIC
    ),
    ACCESSORY_CHILLI_BEAN(
        "Chilli Bean",
        "sg.cosmetic.accessory.chilli_bean",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>UNDERLAY!"),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.ACCESSORY,
        "chilli_bean_bomb",
        ItemRarity.EPIC
    ),
    HAT_FOOTBALL_HELMET(
        "Football Helmet",
        "sg.cosmetic.hat.football_helmet",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>GAME ON!"),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "football_helmet",
        ItemRarity.EPIC
    ),
    ACCESSORY_GOO_BACKPACK(
        "Goo Backpack",
        "sg.cosmetic.accessory.goo_backpack",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>You can never have enough goo."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.ACCESSORY,
        "goo_backpack",
        ItemRarity.EPIC
    ),

    // Legendary
    HAT_PENNY_RV(
        "Penny",
        "sg.cosmetic.hat.penny_rv",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Crazy Dave's best friend."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "penny_rv",
        ItemRarity.LEGENDARY
    ),
    HAT_ROCKET_SHUTTLE(
        "Rocket Shuttle",
        "sg.cosmetic.hat.rocket_shuttle",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Take off in, T-minus 3 seconds."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "rocket_shuttle",
        ItemRarity.LEGENDARY
    ),
    HAT_TREASURE_YETI(
        "Treasure Yeti",
        "sg.cosmetic.hat.treasure_yeti",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Bigfoot's frosty brother."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "yeti_hat",
        ItemRarity.LEGENDARY,
        isColorable = true
    ),
    HAT_TURTLE_ROCKET(
        "Timmy (Rocket)",
        "sg.cosmetic.hat.turtle.rocket",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>I'm a rocket man!"),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "turtle_hat_rocket",
        ItemRarity.LEGENDARY
    ),

    // Mythic
    HAT_CRAZY_DAVE(
        "Crazy Dave",
        "sg.cosmetic.hat.crazy_dave",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>*unintelligible rambling noises*."),
        CosmeticObtainmentSource.GENERIC_MACHINE,
        ItemType.HAT,
        "crazy_dave",
        ItemRarity.MYTHIC
    ),

    // Special
    ACCESSORY_GOLDEN_GNOME(
        "Golden Gnome",
        "sg.cosmetic.accessory.golden_gnome",
        Formatting.allTags.deserialize("$SG_FONT_TAG<!i><gray>Fa La La!"),
        CosmeticObtainmentSource.MAX_RANK,
        ItemType.ACCESSORY,
        "golden_gnome",
        ItemRarity.SPECIAL,
        isHidden = true
    );
}