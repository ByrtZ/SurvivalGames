package dev.byrt.survivalgames.cosmetic

import dev.byrt.survivalgames.item.type.ItemType
import dev.byrt.survivalgames.library.Sounds
import dev.byrt.survivalgames.library.Translation
import dev.byrt.survivalgames.player.data.SGPlayerData
import dev.byrt.survivalgames.plugin
import dev.byrt.survivalgames.text.Formatting
import dev.byrt.survivalgames.text.SG_FONT_TAG
import dev.byrt.survivalgames.util.Keys
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemFlag
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import java.io.File

@Suppress("unstableApiUsage")
object Cosmetics {
    fun isCosmeticUnlocked(player: Player, cosmetic: Cosmetic): Boolean {
        val playerConfig = SGPlayerData.getPlayerConfiguration(player)
        val rawUnlockedCosmetics = playerConfig.getList("${player.uniqueId}.cosmetics") ?: emptyList()
        val unlockedCosmetics = rawUnlockedCosmetics.mapNotNull { it as? String }.toMutableList()
        return unlockedCosmetics.contains(cosmetic.cosmeticId)
    }

    fun unlockCosmetic(player: Player, cosmetic: Cosmetic) {
        val playerConfig = SGPlayerData.getPlayerConfiguration(player)
        val rawUnlockedCosmetics = playerConfig.getList("${player.uniqueId}.cosmetics") ?: emptyList()
        val unlockedCosmetics = rawUnlockedCosmetics.mapNotNull { it as? String }.toMutableList()
        if(unlockedCosmetics.contains(cosmetic.cosmeticId)) return

        unlockedCosmetics.add(cosmetic.cosmeticId)
        playerConfig.set("${player.uniqueId}.cosmetics", unlockedCosmetics)
        playerConfig.save(File("${plugin.dataFolder}/players", "${player.uniqueId}.yml"))

        val cosmeticItem = getCosmeticItem(cosmetic)
        player.sendMessage(Formatting.allTags.deserialize("${Translation.Generic.ITEM_RECEIVED_PREFIX}$SG_FONT_TAG<playercolour>You received: ").append(cosmeticItem.effectiveName().hoverEvent(cosmeticItem)))
        player.playSound(Sounds.Misc.LEVEL_UP)
    }

    fun getCosmeticItem(cosmetic: Cosmetic): ItemStack {
        val cosmeticItem = ItemStack(if(cosmetic.isColorable) Material.LEATHER_HORSE_ARMOR else Material.RESIN_CLUMP, 1)
        val cosmeticItemMeta = cosmeticItem.itemMeta
        cosmeticItemMeta.displayName(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><${cosmetic.cosmeticRarity.rarityColour}>${cosmetic.cosmeticName}"))
        val cosmeticLore = buildCosmeticLore(Formatting.allTags.deserialize("<!i><white>${cosmetic.cosmeticRarity.asMiniMessage()}${cosmetic.cosmeticType.asMiniMessage()}"), Formatting.allTags.deserialize("<!i>"), cosmetic.cosmeticLore, Formatting.allTags.deserialize("<!i>"), cosmetic.cosmeticObtainment.obtainmentSourceComponent)
        cosmeticItemMeta.lore(cosmeticLore)

        if(cosmetic.cosmeticType == ItemType.HAT) {
            val cosmeticEquippable = cosmeticItemMeta.equippable
            cosmeticEquippable.slot = EquipmentSlot.HEAD
            cosmeticItemMeta.setEquippable(cosmeticEquippable)
        }
        cosmeticItemMeta.persistentDataContainer.set(Keys.COSMETIC, PersistentDataType.STRING, cosmetic.cosmeticId)
        cosmeticItemMeta.persistentDataContainer.set(Keys.IS_COSMETIC, PersistentDataType.BOOLEAN, true)
        cosmeticItemMeta.itemModel = NamespacedKey("minecraft", cosmetic.cosmeticModel)
        cosmeticItemMeta.addItemFlags(ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_DYE, ItemFlag.HIDE_ATTRIBUTES)
        cosmeticItemMeta.tooltipStyle = cosmetic.cosmeticRarity.tooltip
        cosmeticItem.itemMeta = cosmeticItemMeta
        return cosmeticItem
    }

    fun equipCosmetic(player: Player, cosmetic: Cosmetic, isReequipped: Boolean) {
        val playerConfig = SGPlayerData.getPlayerConfiguration(player)
        val rawUnlockedCosmetics = playerConfig.getList("${player.uniqueId}.cosmetics") ?: emptyList()
        val unlockedCosmetics = rawUnlockedCosmetics.mapNotNull { it as? String }.toMutableList()
        if(unlockedCosmetics.contains(cosmetic.cosmeticId)) {
            val cosmeticItem = getCosmeticItem(cosmetic)
            when(cosmetic.cosmeticType) {
                ItemType.HAT -> {
                    player.inventory.setHelmet(cosmeticItem)
                    playerConfig.set("${player.uniqueId}.cosmetic_equipped_hat", cosmetic.cosmeticId)
                }
                ItemType.ACCESSORY -> {
                    player.inventory.setItemInOffHand(cosmeticItem)
                    playerConfig.set("${player.uniqueId}.cosmetic_equipped_accessory", cosmetic.cosmeticId)
                }
                else -> { player.sendMessage(Formatting.allTags.deserialize("$SG_FONT_TAG<red>Invalid cosmetic type, please contact an admin if you see this.")) }
            }
            playerConfig.save(File("${plugin.dataFolder}/players", "${player.uniqueId}.yml"))
            if(!isReequipped) {
                player.sendMessage(Formatting.allTags.deserialize("$SG_FONT_TAG<playercolour>You equipped the ").append(cosmeticItem.effectiveName().hoverEvent(cosmeticItem)).append(Formatting.allTags.deserialize(" $SG_FONT_TAG<playercolour>cosmetic.")))
                player.playSound(Sounds.Timer.STARTING_TICK)
            }
        } else {
            player.sendMessage(Formatting.allTags.deserialize("$SG_FONT_TAG<red>You do not have this cosmetic unlocked!"))
            player.playSound(Sounds.Misc.INTERFACE_ERROR)
        }
    }

    fun equipCosmetics(player: Player) {
        val equippedHat = getEquippedCosmetic(player, ItemType.HAT)
        val equippedAccessory = getEquippedCosmetic(player, ItemType.ACCESSORY)
        if(equippedHat != Cosmetic.INVALID_COSMETIC) {
            equipCosmetic(player, equippedHat, true)
        }
        if(equippedAccessory != Cosmetic.INVALID_COSMETIC) {
            equipCosmetic(player, equippedAccessory, true)
        }
    }

    fun unequipCosmetic(player: Player, cosmeticType: ItemType) {
        val playerConfig = SGPlayerData.getPlayerConfiguration(player)
        when(cosmeticType) {
            ItemType.HAT -> {
                player.inventory.setHelmet(null)
                playerConfig.set("${player.uniqueId}.cosmetic_equipped_hat", "")
            }
            ItemType.ACCESSORY -> {
                player.inventory.setItemInOffHand(null)
                playerConfig.set("${player.uniqueId}.cosmetic_equipped_accessory", "")
            }
            else -> { player.sendMessage(Formatting.allTags.deserialize("<red>Invalid cosmetic type, please contact an admin if you see this.")) }
        }
        playerConfig.save(File("${plugin.dataFolder}/players", "${player.uniqueId}.yml"))
        player.sendMessage(Formatting.allTags.deserialize("$SG_FONT_TAG<playercolour>You unequipped your ${cosmeticType.typeName.lowercase()}."))
        player.playSound(Sounds.Timer.STARTING_TICK)
    }

    fun giveCosmeticItem(player: Player, cosmetic: Cosmetic) {
        val cosmeticItem = getCosmeticItem(cosmetic)
        player.inventory.addItem(cosmeticItem)
        player.sendMessage(Formatting.allTags.deserialize("${Translation.Generic.ITEM_RECEIVED_PREFIX}$SG_FONT_TAG<playercolour>You received: ").append(cosmeticItem.effectiveName().hoverEvent(cosmeticItem)))
        player.playSound(Sounds.Timer.STARTING_TICK)
    }

    fun getEquippedCosmetic(player: Player, cosmeticType: ItemType): Cosmetic {
        val playerConfig = SGPlayerData.getPlayerConfiguration(player)
        return when(cosmeticType) {
            ItemType.HAT -> getCosmeticById(playerConfig.get("${player.uniqueId}.cosmetic_equipped_hat").toString())
            ItemType.ACCESSORY -> getCosmeticById(playerConfig.get("${player.uniqueId}.cosmetic_equipped_accessory").toString())
            else -> Cosmetic.INVALID_COSMETIC
        }
    }

    fun getCosmeticById(string: String): Cosmetic {
        for(cosmetic in Cosmetic.entries) {
            if(cosmetic.cosmeticId == string) {
                return cosmetic
            }
        }
        return Cosmetic.INVALID_COSMETIC
    }

    fun buildCosmeticLore(vararg components: Component): List<Component> = components.asList()
}